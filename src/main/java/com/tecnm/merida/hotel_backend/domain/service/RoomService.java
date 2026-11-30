package com.tecnm.merida.hotel_backend.domain.service;

import com.tecnm.merida.hotel_backend.domain.Room;
import com.tecnm.merida.hotel_backend.domain.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomService {

    @Autowired
    private RoomRepository roomRepository;

    public List<Room> getAll() {
        return roomRepository.getAll();
    }

    public Optional<Room> getRoom(int roomId) {
        return roomRepository.getRoom(roomId);
    }

    public Optional<List<Room>> getByRoomType(int roomTypeId) {
        return roomRepository.getByRoomType(roomTypeId);
    }

    public Room save(Room room) {
        return roomRepository.save(room);
    }

    public Optional<Room> update(int roomId, Room room) {
        return getRoom(roomId).map(existing -> {
            room.setRoomId(roomId);
            return roomRepository.save(room);
        });
    }

    public boolean delete(int roomId) {
        if (getRoom(roomId).isPresent()) {
            roomRepository.delete(roomId);
            return true;
        }
        return false;
    }
}
