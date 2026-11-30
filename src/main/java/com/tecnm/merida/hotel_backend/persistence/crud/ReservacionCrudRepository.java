
package com.tecnm.merida.hotel_backend.persistence.crud;

import com.tecnm.merida.hotel_backend.persistence.entity.Reservacion;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ReservacionCrudRepository
        extends CrudRepository<Reservacion, Integer> {

    List<Reservacion> findByIdHuesped(String idHuesped);
}
