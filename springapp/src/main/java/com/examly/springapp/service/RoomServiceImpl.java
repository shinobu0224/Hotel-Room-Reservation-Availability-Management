package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Room;
import com.examly.springapp.repository.RoomRepo;

@Service
public class RoomServiceImpl implements RoomService {
    
    private final RoomRepo roomRepo;
    public RoomServiceImpl(RoomRepo roomRepo) {
        this.roomRepo = roomRepo;
    }

    @Override
    public Room addnewRoom(Room room){
        return roomRepo.save(room);
    }

    @Override
    public List<Room> getAllRooms(){
        return roomRepo.findAll();
    }

    @Override
    public Room getRoomById(int id){
        return roomRepo.findById(id).orElse(null);
    }

    @Override
    public Room updateRoom(int id, Room room) {
        Room existing = roomRepo.findById(id).orElse(null);
        if(existing == null){
            return null;
        }
        existing.setRoomNumber(room.getRoomNumber());
        existing.setPricePerNight(room.getPricePerNight());
        existing.setAvailable(room.isAvailable());
        existing.setRoomCategory(room.getRoomCategory());

        return roomRepo.save(existing);
    }

    @Override
    public List<Room> getRoomByCategoryName(String categoryName){
        return roomRepo.findByRoomCategory_CategoryName(categoryName);
    }

    @Override
    public List<Room> getRoomByNumber(String roomNumber){
        return roomRepo.findByRoomNumber(roomNumber);
    }
}
