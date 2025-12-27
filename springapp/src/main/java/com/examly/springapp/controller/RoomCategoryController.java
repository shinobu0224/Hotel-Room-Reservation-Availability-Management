package com.examly.springapp.controller;


import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;

@RestController
@RequestMapping("/api")
public class RoomCategoryController {

    private final RoomCategoryService roomCategoryService;
    public RoomCategoryController(RoomCategoryService roomCategoryService){
        this.roomCategoryService = roomCategoryService;
    }

    @PostMapping("/room-categories")
    public ResponseEntity<RoomCategory> addNewCategoryRoom(@RequestBody RoomCategory newCategory){
        RoomCategory addedCategory = roomCategoryService.addNewRoomCategory(newCategory);
        return ResponseEntity.status(201).body(addedCategory);
    }

    @GetMapping("/room-categories")
    public ResponseEntity<List<RoomCategory>> getAllCategoriesRooms(){
        List<RoomCategory> allCategories = roomCategoryService.getAllRoomCategories();
        if(allCategories.isEmpty()){
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.ok(allCategories);
        }
    }

    @GetMapping("/room-categories/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable int id){
        RoomCategory roomCategory = roomCategoryService.getRoomCategoryById(id);
        if(roomCategory == null) {
            return ResponseEntity.status(404).body("Room category not found");
        } else {
            return ResponseEntity.status(200).body(roomCategory);
        }
    }

    @PutMapping("/room-categories/{id}")
    public ResponseEntity<RoomCategory> updateCategoryRoom(@PathVariable int id, @RequestBody RoomCategory roomCategory){
        RoomCategory updated = roomCategoryService.updateRoomCategory(id, roomCategory);
        if(updated == null){
            return ResponseEntity.status(404).build();
        }else{
            return ResponseEntity.status(200).body(updated);
        }
    }

    @GetMapping("/room-categories/page/{page}/{size}")
    public ResponseEntity<Page<RoomCategory>> getRoomCategoriesByPage(
        @PathVariable int page,
        @PathVariable int size
    ){
        Page<RoomCategory> categories = roomCategoryService.getRoomCategoriesByPage(page, size);
        return ResponseEntity.ok(categories);
    }

    @DeleteMapping("")
    public void placeholder3(){}
}
