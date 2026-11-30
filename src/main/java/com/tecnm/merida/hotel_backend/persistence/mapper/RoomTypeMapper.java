package com.tecnm.merida.hotel_backend.persistence.mapper;

import com.tecnm.merida.hotel_backend.domain.RoomType;
import com.tecnm.merida.hotel_backend.persistence.entity.TipoHabitacion;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RoomTypeMapper {

    @Mappings({
            @Mapping(source = "idTipoHabitacion", target = "roomTypeId"),
            @Mapping(source = "descripcion", target = "roomType"),
            @Mapping(source = "estado", target = "active")
    })
    RoomType toRoomType(TipoHabitacion tipoHabitacion);
    List<RoomType> toRoomTypes(List<TipoHabitacion> tiposHabitacion);

    @InheritInverseConfiguration
    @Mapping(target = "habitaciones", ignore = true)
    TipoHabitacion toTipoHabitacion(RoomType roomType);
}
