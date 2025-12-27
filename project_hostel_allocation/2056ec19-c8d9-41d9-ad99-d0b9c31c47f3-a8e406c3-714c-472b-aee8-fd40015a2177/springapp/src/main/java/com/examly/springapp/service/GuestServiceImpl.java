package com.examly.springapp.service;

import com.examly.springapp.model.Guest;
import com.examly.springapp.repository.GuestRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class GuestServiceImpl implements GuestService {
    
    @Autowired
    private GuestRepo guestRepo;
    
    @Override
    public Guest saveGuest(Guest guest) {
        return guestRepo.save(guest);
    }
    
    @Override
    public List<Guest> getAllGuests() {
        return guestRepo.findAll();
    }
    
    @Override
    public Optional<Guest> getGuestById(int id) {
        return guestRepo.findById(id);
    }
    
    @Override
    public Guest updateGuest(int id, Guest guest) {
        if (guestRepo.existsById(id)) {
            guest.setGuestId(id);
            return guestRepo.save(guest);
        }
        return null;
    }
    
    @Override
    public void deleteGuest(int id) {
        guestRepo.deleteById(id);
    }
    
    @Override
    public Optional<Guest> getGuestByPhone(String phone) {
        return guestRepo.findByPhone(phone);
    }
    
    @Override
    public Optional<Guest> getGuestByEmail(String email) {
        return guestRepo.findByEmail(email);
    }
    
    @Override
    public List<Guest> getGuestsByPhone(String phone) {
        return guestRepo.findAllByPhone(phone);
    }
    
    @Override
    public List<Guest> getGuestsByEmail(String email) {
        return guestRepo.findAllByEmail(email);
    }
}
