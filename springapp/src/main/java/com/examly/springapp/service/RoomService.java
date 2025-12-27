package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Room;

public interface RoomService {
    Room addnewRoom(Room room);
    List<Room> getAllRooms();
    Room getRoomById(int id);
    Room updateRoom(int id, Room room);
    List<Room> getRoomByCategoryName(String categoryName);
    List<Room> getRoomByNumber(String roomNumber);
}
