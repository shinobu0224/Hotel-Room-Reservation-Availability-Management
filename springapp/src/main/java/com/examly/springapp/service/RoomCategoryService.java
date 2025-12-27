package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.RoomCategory;

public interface RoomCategoryService {
    RoomCategory addNewRoomCategory(RoomCategory roomCategory);
    List<RoomCategory> getAllRoomCategories();
    RoomCategory getRoomCategoryById(int id);
    RoomCategory updateRoomCategory(int id, RoomCategory roomCategory);
    Page<RoomCategory> getRoomCategoriesByPage(int page, int size);
}
