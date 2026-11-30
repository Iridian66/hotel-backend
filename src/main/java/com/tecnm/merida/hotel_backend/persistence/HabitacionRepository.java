package com.tecnm.merida.hotel_backend.persistence;

import com.tecnm.merida.hotel_backend.domain.Room;
import com.tecnm.merida.hotel_backend.domain.repository.RoomRepository;
import com.tecnm.merida.hotel_backend.persistence.crud.HabitacionCrudRepository;
import com.tecnm.merida.hotel_backend.persistence.entity.Habitacion;
import com.tecnm.merida.hotel_backend.persistence.mapper.RoomMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class HabitacionRepository implements RoomRepository {

    @Autowired
    private HabitacionCrudRepository habitacionCrudRepository;

    @Autowired
    private RoomMapper mapper;

    @Override
    public List<Room> getAll() {
        List<Habitacion> habitaciones = (List<Habitacion>) habitacionCrudRepository.findAll();
        return mapper.toRooms(habitaciones);
    }

    @Override
    public Optional<List<Room>> getByRoomType(int idTipoHabitacion) {
        List<Habitacion> habitaciones = habitacionCrudRepository.findByIdTipoHabitacionOrderByNombreAsc(idTipoHabitacion);
        return Optional.of(mapper.toRooms(habitaciones));
    }

    @Override
    public Optional<Room> getLowCapacityRooms(int capacity) {
        return Optional.empty();
    }

    public Optional<List<Room>> getPocaCapacidad(int cantidad) {
        Optional<List<Habitacion>> habitaciones = Optional.ofNullable(habitacionCrudRepository.findByCapacidadPersonasLessThanAndEstado(cantidad, true));
        return habitaciones.map(habs -> mapper.toRooms(habs));
    }

    @Override
    public Optional<Room> getRoom(int idHabitacion) {
        return habitacionCrudRepository.findById(idHabitacion).map(habitacion -> mapper.toRoom(habitacion));
    }

    @Override
    public Room save(Room room) {
        Habitacion habitacion = mapper.toHabitacion(room);
        return mapper.toRoom(habitacionCrudRepository.save(habitacion));
    }

    @Override
    public void delete(int idHabitacion) {
        habitacionCrudRepository.deleteById(idHabitacion);
    }
}
