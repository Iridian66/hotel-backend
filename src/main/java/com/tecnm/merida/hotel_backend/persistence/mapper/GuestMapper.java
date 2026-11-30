
package com.tecnm.merida.hotel_backend.persistence.mapper;

import com.tecnm.merida.hotel_backend.domain.Guest;
import com.tecnm.merida.hotel_backend.persistence.entity.Huesped;

import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GuestMapper {

    @Mapping(source = "id", target = "guestId")
    @Mapping(source = "nombre", target = "name")
    @Mapping(source = "apellidos", target = "lastName")
    @Mapping(source = "celular", target = "phone")
    @Mapping(source = "direccion", target = "address")
    @Mapping(source = "correoElectronico", target = "email")
    Guest toGuest(Huesped huesped);

    List<Guest> toGuests(List<Huesped> huespedes);

    @InheritInverseConfiguration
    @Mapping(target = "reservaciones", ignore = true)
    @Mapping(target = "password", ignore = true)
    Huesped toHuesped(Guest guest);
}
