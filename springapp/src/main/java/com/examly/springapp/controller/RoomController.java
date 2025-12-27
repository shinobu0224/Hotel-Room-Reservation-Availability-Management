package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Room;
import com.examly.springapp.service.RoomService;

@RestController
@RequestMapping("/api")
public class RoomController {

    private final RoomService roomService;
    public RoomController(RoomService roomService){
        this.roomService = roomService;
    }

    @PostMapping("/rooms")
    public ResponseEntity<Room> addRoom(@RequestBody Room room){
        Room newRoom = roomService.addnewRoom(room);
        return ResponseEntity.status(201).body(newRoom);
    }

    @GetMapping("/rooms")
    public ResponseEntity<List<Room>> getAllSavedRooms() {
        return ResponseEntity.ok(roomService.getAllRooms());
    }

    @GetMapping("/rooms/{id}")
    public ResponseEntity<Room> fetchRoomFromId(@PathVariable int id) {
        Room fetched = roomService.getRoomById(id);
        if(fetched == null){
            return ResponseEntity.notFound().build();
        }else{
            return ResponseEntity.ok(fetched);
        }
    }

    @PutMapping("/rooms/{id}")
    public ResponseEntity<Room> updateRooms(
        @PathVariable int id,
        @RequestBody Room room
    ){
        Room updated = roomService.updateRoom(id, room);
        if(updated == null){
            return ResponseEntity.notFound().build();
        }else{
            return ResponseEntity.ok(updated);
        }
    }

    @GetMapping("/rooms/number/{roomNumber}")
    public ResponseEntity<?> getRoomsByNumber(@PathVariable String roomNumber){
        List<Room> list = roomService.getRoomByNumber(roomNumber);
        if(list.isEmpty()){
            return ResponseEntity.status(404).body("No room found with number: "+roomNumber);
        }
        return ResponseEntity.status(200).body(list);
    }

    @GetMapping("/rooms/category/{categoryName}")
    public ResponseEntity<?> getRoomsByCategory(@PathVariable String categoryName){
        List<Room> list = roomService.getRoomByCategoryName(categoryName);
        if(list.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(200).body(list);
    }
}
