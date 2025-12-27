package com.examly.springapp.controller;

import com.examly.springapp.model.Guest;
import com.examly.springapp.service.GuestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/guests")
public class GuestController {
    
    @Autowired
    private GuestService guestService;
    
    @PostMapping
    public ResponseEntity<?> createGuest(@RequestBody Guest guest) {
        Guest saved = guestService.saveGuest(guest);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    
    @GetMapping
    public ResponseEntity<?> getAllGuests() {
        List<Guest> guests = guestService.getAllGuests();
        return ResponseEntity.ok(guests);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getGuestById(@PathVariable int id) {
        Optional<Guest> guest = guestService.getGuestById(id);
        if (guest.isPresent()) {
            return ResponseEntity.ok(guest.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateGuest(@PathVariable int id, @RequestBody Guest guest) {
        Guest updated = guestService.updateGuest(id, guest);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteGuest(@PathVariable int id) {
        guestService.deleteGuest(id);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/phone/{phone}")
    public ResponseEntity<?> getGuestByPhone(@PathVariable String phone) {
        List<Guest> guests = guestService.getGuestsByPhone(phone);
        if (guests.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No guest found with phone: " + phone);
        }
        return ResponseEntity.ok(guests);
    }
    
    @GetMapping("/email/{email}")
    public ResponseEntity<?> getGuestByEmail(@PathVariable String email) {
        List<Guest> guests = guestService.getGuestsByEmail(email);
        return ResponseEntity.ok(guests);
    }
}
