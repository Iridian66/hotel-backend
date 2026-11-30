
package com.tecnm.merida.hotel_backend.persistence.mapper;

import com.tecnm.merida.hotel_backend.domain.ReservationItem;
import com.tecnm.merida.hotel_backend.persistence.entity.ReservacionHabitacion;

import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface ReservationItemMapper {

    @Mappings({
            @Mapping(source = "id.idHabitacion", target = "roomId"),
            @Mapping(source = "noches", target = "nights"),
            @Mapping(source = "total", target = "total"),
            @Mapping(source = "estado", target = "active")
    })
    ReservationItem toReservationItem(
            ReservacionHabitacion reservacion
    );

    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target = "id.idReservacion", ignore = true),
            @Mapping(target = "reservacion", ignore = true),
            @Mapping(target = "habitacion", ignore = true)
    })
    ReservacionHabitacion toReservacionHabitacion(
            ReservationItem item
    );
}
