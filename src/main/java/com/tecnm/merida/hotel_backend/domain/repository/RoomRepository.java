package com.tecnm.merida.hotel_backend.domain.repository;

import com.tecnm.merida.hotel_backend.domain.Room;
import java.util.List;
import java.util.Optional;

public interface RoomRepository {
    List<Room> getAll();
    Optional<List<Room>> getByRoomType(int roomTypeId);
    Optional<Room> getLowCapacityRooms(int capacity);
    Optional<Room> getRoom(int roomId);
    Room save(Room room);
    void delete(int roomId);
}
