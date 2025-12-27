package com.examly.springapp.service;

import com.examly.springapp.model.Room;
import java.util.List;
import java.util.Optional;

public interface RoomService {
    Room saveRoom(Room room);
    List<Room> getAllRooms();
    Optional<Room> getRoomById(int id);
    Room updateRoom(int id, Room room);
    void deleteRoom(int id);
    Optional<Room> getRoomByNumber(String roomNumber);
    List<Room> getRoomsByCategoryName(String categoryName);
    List<Room> getRoomsByNumber(String roomNumber);
}
