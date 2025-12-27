package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService {
    
    private final RoomCategoryRepo roomCategoryRepo;
    public RoomCategoryServiceImpl(RoomCategoryRepo roomCategoryRepo){
        this.roomCategoryRepo = roomCategoryRepo;
    }

    @Override
    public RoomCategory addNewRoomCategory(RoomCategory roomCategory){
        return roomCategoryRepo.save(roomCategory);
    }

    @Override
    public List<RoomCategory> getAllRoomCategories(){
        return roomCategoryRepo.findAll();
    }

    @Override
    public RoomCategory getRoomCategoryById(int id){
        return roomCategoryRepo.findById(id).orElse(null);
    }

    @Override
    public RoomCategory updateRoomCategory(int id, RoomCategory roomCategory){
        RoomCategory toBeUpdated = roomCategoryRepo.findById(id).orElse(null);
        if(toBeUpdated == null){
            return null;
        }
        toBeUpdated.setCategoryName(roomCategory.getCategoryName());
        return roomCategoryRepo.save(toBeUpdated);
    }

    @Override
    public Page<RoomCategory> getRoomCategoriesByPage(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return roomCategoryRepo.findAll(pageable);
    }
}
