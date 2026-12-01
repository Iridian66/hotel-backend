
package com.tecnm.merida.hotel_backend.persistence;

import com.tecnm.merida.hotel_backend.domain.Reservation;
import com.tecnm.merida.hotel_backend.persistence.crud.HabitacionCrudRepository;
import com.tecnm.merida.hotel_backend.persistence.crud.HuespedCrudRepository;
import com.tecnm.merida.hotel_backend.persistence.crud.ReservacionCrudRepository;
import com.tecnm.merida.hotel_backend.persistence.entity.Habitacion;
import com.tecnm.merida.hotel_backend.persistence.entity.Huesped;
import com.tecnm.merida.hotel_backend.persistence.entity.Reservacion;
import com.tecnm.merida.hotel_backend.persistence.entity.ReservacionHabitacion;
import com.tecnm.merida.hotel_backend.persistence.entity.ReservacionHabitacionPK;
import com.tecnm.merida.hotel_backend.persistence.mapper.ReservationMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Repository
public class ReservacionRepository {

    @Autowired
    private ReservacionCrudRepository reservacionCrudRepository;

    @Autowired
    private HuespedCrudRepository huespedCrudRepository;

    @Autowired
    private HabitacionCrudRepository habitacionCrudRepository;

    @Autowired
    private ReservationMapper reservationMapper;

    @Transactional(readOnly = true)
    public List<Reservation> getAll() {

        List<Reservacion> reservaciones = StreamSupport
                .stream(
                        reservacionCrudRepository.findAll().spliterator(),
                        false
                )
                .collect(Collectors.toList());

        return reservationMapper.toReservations(reservaciones);
    }

    @Transactional(readOnly = true)
    public Optional<List<Reservation>> getByGuest(String guestId) {

        List<Reservacion> reservaciones =
                reservacionCrudRepository.findByIdHuesped(guestId);

        if (reservaciones.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(
                reservationMapper.toReservations(reservaciones)
        );
    }

    @Transactional
    public Reservation save(Reservation reservation) {



        // 1. Comprobar que el huésped exista
        Huesped huesped = huespedCrudRepository
                .findById(reservation.getGuestId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Guest not found: " + reservation.getGuestId()
                        )
                );

        // 2. Convertir la reservación principal
        Reservacion reservacion =
                reservationMapper.toReservacion(reservation);

        reservacion.setIdHuesped(huesped.getId());

        // 3. Crear los detalles
        List<ReservacionHabitacion> detalles = new ArrayList<>();

        for (var item : reservation.getItems()) {

            // Comprobar que la habitación exista
            Habitacion habitacion = habitacionCrudRepository
                    .findById(item.getRoomId())
                    .orElseThrow(() ->
                            new IllegalArgumentException(
                                    "Room not found: " + item.getRoomId()
                            )
                    );

            // Crear la llave compuesta
            ReservacionHabitacionPK id =
                    new ReservacionHabitacionPK();

            id.setIdHabitacion(habitacion.getIdHabitacion());

            // Convertir los datos del detalle
            ReservacionHabitacion detalle =
                    new ReservacionHabitacion();

            detalle.setId(id);
            detalle.setNoches(item.getNights());
            detalle.setTotal(item.getTotal());
            detalle.setEstado(item.isActive());

            // Asignar las relaciones
            detalle.setReservacion(reservacion);
            detalle.setHabitacion(habitacion);

            detalles.add(detalle);
        }

        // 4. Relacionar los detalles con la reservación
        reservacion.setHabitaciones(detalles);

        // 5. Guardar el maestro y sus detalles mediante CascadeType.ALL
        Reservacion saved =
                reservacionCrudRepository.save(reservacion);

        // 6. Convertir el resultado al modelo de dominio
        return reservationMapper.toReservation(saved);
    }
    @Transactional
    public Optional<Reservation> update(int id, Reservation reservation) {

        // 1. Buscar la reservación existente
        Optional<Reservacion> optionalReservacion =
                reservacionCrudRepository.findById(id);

        if (optionalReservacion.isEmpty()) {
            return Optional.empty();
        }

        Reservacion reservacion = optionalReservacion.get();

        // 2. Comprobar que el huésped exista
        Huesped huesped = huespedCrudRepository
                .findById(reservation.getGuestId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Guest not found: " + reservation.getGuestId()
                        )
                );

        // 3. Actualizar los datos principales (maestro)
        reservacion.setIdHuesped(huesped.getId());
        reservacion.setFecha(reservation.getDate());
        reservacion.setMedioPago(reservation.getPaymentMethod());
        reservacion.setComentario(reservation.getComment());
        reservacion.setEstado(reservation.getState());

        // 4. Preparar los nuevos detalles recibidos
        Map<Integer, com.tecnm.merida.hotel_backend.domain.ReservationItem>
                itemsPorHabitacion = new HashMap<>();

        for (var item : reservation.getItems()) {
            itemsPorHabitacion.put(item.getRoomId(), item);
        }

        List<ReservacionHabitacion> detalles = reservacion.getHabitaciones();

        if (detalles == null) {
            detalles = new ArrayList<>();
            reservacion.setHabitaciones(detalles);
        }

        // 5. Eliminar los detalles que ya no vienen en la actualización
        detalles.removeIf(detalle ->
                !itemsPorHabitacion.containsKey(
                        detalle.getHabitacion().getIdHabitacion()
                )
        );

        // 6. Actualizar los detalles existentes
        Set<Integer> habitacionesExistentes = new HashSet<>();

        for (ReservacionHabitacion detalle : detalles) {

            Integer roomId = detalle.getHabitacion().getIdHabitacion();

            var item = itemsPorHabitacion.get(roomId);

            detalle.setNoches(item.getNights());
            detalle.setTotal(item.getTotal());
            detalle.setEstado(item.isActive());

            habitacionesExistentes.add(roomId);
        }

        // 7. Agregar las habitaciones nuevas
        for (var item : reservation.getItems()) {

            if (habitacionesExistentes.contains(item.getRoomId())) {
                continue;
            }

            Habitacion habitacion = habitacionCrudRepository
                    .findById(item.getRoomId())
                    .orElseThrow(() ->
                            new IllegalArgumentException(
                                    "Room not found: " + item.getRoomId()
                            )
                    );

            ReservacionHabitacionPK idDetalle =
                    new ReservacionHabitacionPK();

            idDetalle.setIdHabitacion(habitacion.getIdHabitacion());

            ReservacionHabitacion nuevoDetalle =
                    new ReservacionHabitacion();

            nuevoDetalle.setId(idDetalle);
            nuevoDetalle.setNoches(item.getNights());
            nuevoDetalle.setTotal(item.getTotal());
            nuevoDetalle.setEstado(item.isActive());

            nuevoDetalle.setReservacion(reservacion);
            nuevoDetalle.setHabitacion(habitacion);

            detalles.add(nuevoDetalle);
        }

        // 8. Guardar maestro y detalles
        Reservacion updated =
                reservacionCrudRepository.save(reservacion);

        return Optional.of(
                reservationMapper.toReservation(updated)
        );
    }

    @Transactional
    public boolean delete(int id) {

        // 1. Buscar la reservación
        Optional<Reservacion> optionalReservacion =
                reservacionCrudRepository.findById(id);

        if (optionalReservacion.isEmpty()) {
            return false;
        }

        // 2. Eliminar el maestro
        // CascadeType.ALL elimina también sus detalles
        reservacionCrudRepository.delete(optionalReservacion.get());

        return true;
    }
}
