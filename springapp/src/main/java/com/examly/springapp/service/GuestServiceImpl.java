package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Guest;
import com.examly.springapp.repository.GuestRepo;

@Service
public class GuestServiceImpl implements GuestService {
    
    private final GuestRepo guestRepo;
    public GuestServiceImpl(GuestRepo guestRepo){
        this.guestRepo = guestRepo;
    }

    @Override
    public Guest addGuest(Guest guest){
        return guestRepo.save(guest);
    }

    @Override
    public List<Guest> getAllGuest(){
        return guestRepo.findAll();
    }

    @Override
    public Guest getGuestById(int id){
        return guestRepo.findById(id).orElse(null);
    }

    @Override
    public Guest updateGuest(int id, Guest guest){
        Guest existing = guestRepo.findById(id).orElse(null);
        if(existing == null){
            return null;
        }else{
            existing.setName(guest.getName());
            existing.setPhone(guest.getPhone());
            existing.setEmail(guest.getEmail());

            return guestRepo.save(existing);
        }
    }

    @Override
    public List<Guest> getGuestByPhone(String phone){
        return guestRepo.findByPhone(phone);
    }

    @Override
    public List<Guest> getGuestByEmail(String email){
        return guestRepo.findByEmail(email);
    }
}
