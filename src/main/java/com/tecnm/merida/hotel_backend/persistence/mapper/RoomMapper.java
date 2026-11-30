
package com.tecnm.merida.hotel_backend.persistence.mapper;

import com.tecnm.merida.hotel_backend.domain.Room;
import com.tecnm.merida.hotel_backend.persistence.entity.Habitacion;

import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RoomMapper {

    @Mappings({

            @Mapping(source = "idHabitacion", target = "roomId"),
            @Mapping(source = "nombre", target = "name"),
            @Mapping(source = "idTipoHabitacion", target = "roomTypeId"),
            @Mapping(source = "numeroHabitacion", target = "roomNumber"),
            @Mapping(source = "precioNoche", target = "price"),
            @Mapping(source = "capacidadPersonas", target = "capacity"),
            @Mapping(source = "disponibilidad", target = "availability"),
            @Mapping(source = "estado", target = "active"),
            @Mapping(source = "tipoHabitacion", target = "roomType")
    })
    Room toRoom(Habitacion habitacion);

    // ESTE MÉTODO FALTABA
    List<Room> toRooms(List<Habitacion> habitaciones);

    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target = "reservacionHabitaciones", ignore = true)
    })
    Habitacion toHabitacion(Room room);
}
