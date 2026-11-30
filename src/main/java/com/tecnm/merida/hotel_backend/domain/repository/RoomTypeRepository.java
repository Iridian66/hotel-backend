package com.tecnm.merida.hotel_backend.domain.repository;

import com.tecnm.merida.hotel_backend.domain.RoomType;
import java.util.List;
import java.util.Optional;

public interface RoomTypeRepository {
    List<RoomType> getAll();
    Optional<RoomType> getRoomType(int roomTypeId);
    RoomType save(RoomType roomType);
    void delete(int roomTypeId);
}
