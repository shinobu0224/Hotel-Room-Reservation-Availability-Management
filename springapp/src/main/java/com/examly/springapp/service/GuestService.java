package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Guest;

public interface GuestService {
    Guest addGuest(Guest guest);
    List<Guest> getAllGuest();
    Guest getGuestById(int id);
    Guest updateGuest(int id, Guest guest);
    List<Guest> getGuestByPhone(String phone);
    List<Guest> getGuestByEmail(String email);
}
