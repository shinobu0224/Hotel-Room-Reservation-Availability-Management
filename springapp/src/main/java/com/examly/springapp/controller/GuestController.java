package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Guest;
import com.examly.springapp.service.GuestService;

@RestController
@RequestMapping("/api")
public class GuestController {
    
    private final GuestService guestService;
    public GuestController(GuestService guestService){
        this.guestService = guestService;
    }

    @PostMapping("/guests")
    public ResponseEntity<Guest> addNewGuest(@RequestBody Guest guest){
        Guest newGuest = guestService.addGuest(guest);
        return ResponseEntity.status(201).body(newGuest);
    }

    @GetMapping("/guests")
    public ResponseEntity<List<Guest>> getAllGuests(){
        List<Guest> allList = guestService.getAllGuest();
        return ResponseEntity.ok(allList);
    }

    @GetMapping("/guests/{id}")
    public ResponseEntity<Guest> fetchGuestById(@PathVariable int id){
        Guest fetched = guestService.getGuestById(id);
        if(fetched == null){
            return ResponseEntity.notFound().build();
        }else{
            return ResponseEntity.ok(fetched);
        }
    }

    @PutMapping("/guests/{id}")
    public ResponseEntity<Guest> guestUpdater(
        @PathVariable int id,
        @RequestBody Guest guest
    ){
        Guest updatedGuest = guestService.updateGuest(id, guest);
        if(updatedGuest == null){
            return ResponseEntity.notFound().build();
        }else{
            return ResponseEntity.ok(updatedGuest);
        }
    }

    @GetMapping("/guests/phone/{phone}")
    public ResponseEntity<?> getGuestsByPhone(@PathVariable String phone){
        List<Guest> list = guestService.getGuestByPhone(phone);
        if(list.isEmpty()){
            return ResponseEntity.status(204).body("No guest found with phone: "+phone);
        }
        return ResponseEntity.status(200).body(list);
    }

    @GetMapping("/guests/email/{email}")
    public ResponseEntity<List<Guest>> getGuestsByEmail(@PathVariable String email){
        List<Guest> list = guestService.getGuestByEmail(email);
        if(list.isEmpty()){
            return ResponseEntity.status(204).build();
        }
        return ResponseEntity.status(200).body(list);
    }
}  
