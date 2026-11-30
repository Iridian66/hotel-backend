package com.tecnm.merida.hotel_backend.persistence.crud;

import com.tecnm.merida.hotel_backend.persistence.entity.Habitacion;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface HabitacionCrudRepository extends CrudRepository<Habitacion, Integer> {
    List<Habitacion> findByIdTipoHabitacionOrderByNombreAsc(int idTipoHabitacion);
    List<Habitacion> findByCapacidadPersonasLessThanAndEstado(int capacidadPersonas, boolean estado);
}
