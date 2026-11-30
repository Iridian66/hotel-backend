package com.tecnm.merida.hotel_backend.persistence.crud;

import com.tecnm.merida.hotel_backend.persistence.entity.Huesped;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface HuespedCrudRepository extends CrudRepository<Huesped, String> {
    Optional<Huesped> findByCorreoElectronico(String correoElectronico);
}
