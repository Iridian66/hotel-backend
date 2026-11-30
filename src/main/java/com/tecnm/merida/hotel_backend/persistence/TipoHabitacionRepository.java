package com.tecnm.merida.hotel_backend.persistence;

import com.tecnm.merida.hotel_backend.domain.RoomType;
import com.tecnm.merida.hotel_backend.domain.repository.RoomTypeRepository;
import com.tecnm.merida.hotel_backend.persistence.crud.TipoHabitacionCrudRepository;
import com.tecnm.merida.hotel_backend.persistence.entity.TipoHabitacion;
import com.tecnm.merida.hotel_backend.persistence.mapper.RoomTypeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TipoHabitacionRepository implements RoomTypeRepository {

    @Autowired
    private TipoHabitacionCrudRepository tipoHabitacionCrudRepository;

    @Autowired
    private RoomTypeMapper mapper;

    @Override
    public List<RoomType> getAll() {
        List<TipoHabitacion> tiposHabitacion = (List<TipoHabitacion>) tipoHabitacionCrudRepository.findAll();
        return mapper.toRoomTypes(tiposHabitacion);
    }

    @Override
    public Optional<RoomType> getRoomType(int roomTypeId) {
        return tipoHabitacionCrudRepository.findById(roomTypeId).map(mapper::toRoomType);
    }

    @Override
    public RoomType save(RoomType roomType) {
        TipoHabitacion tipoHabitacion = mapper.toTipoHabitacion(roomType);
        return mapper.toRoomType(tipoHabitacionCrudRepository.save(tipoHabitacion));
    }

    @Override
    public void delete(int roomTypeId) {
        tipoHabitacionCrudRepository.deleteById(roomTypeId);
    }
}
