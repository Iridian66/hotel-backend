package com.tecnm.merida.hotel_backend.domain.service;

import com.tecnm.merida.hotel_backend.domain.RoomType;
import com.tecnm.merida.hotel_backend.domain.repository.RoomTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomTypeService {

    @Autowired
    private RoomTypeRepository roomTypeRepository;

    public List<RoomType> getAll() {
        return roomTypeRepository.getAll();
    }

    public Optional<RoomType> getRoomType(int roomTypeId) {
        return roomTypeRepository.getRoomType(roomTypeId);
    }

    public RoomType save(RoomType roomType) {
        return roomTypeRepository.save(roomType);
    }

    public Optional<RoomType> update(int roomTypeId, RoomType roomType) {
        return getRoomType(roomTypeId).map(existing -> {
            roomType.setRoomTypeId(roomTypeId);
            return roomTypeRepository.save(roomType);
        });
    }

    public boolean delete(int roomTypeId) {
        if (getRoomType(roomTypeId).isPresent()) {
            roomTypeRepository.delete(roomTypeId);
            return true;
        }
        return false;
    }
}
