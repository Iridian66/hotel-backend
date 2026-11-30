
package com.tecnm.merida.hotel_backend.persistence.mapper;

import com.tecnm.merida.hotel_backend.domain.Reservation;
import com.tecnm.merida.hotel_backend.persistence.entity.Reservacion;

import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = {ReservationItemMapper.class}
)
public interface ReservationMapper {

    @Mappings({
            @Mapping(source = "idReservacion", target = "reservationId"),
            @Mapping(source = "idHuesped", target = "guestId"),
            @Mapping(source = "fecha", target = "date"),
            @Mapping(source = "medioPago", target = "paymentMethod"),
            @Mapping(source = "comentario", target = "comment"),
            @Mapping(source = "estado", target = "state"),
            @Mapping(source = "habitaciones", target = "items")
    })
    Reservation toReservation(Reservacion reservacion);

    List<Reservation> toReservations(
            List<Reservacion> reservaciones
    );

    @InheritInverseConfiguration
    @Mapping(target = "huesped", ignore = true)
    Reservacion toReservacion(Reservation reservation);
}
