package com.examly.springapp.service;

import com.examly.springapp.model.Guest;
import java.util.List;
import java.util.Optional;

public interface GuestService {
    Guest saveGuest(Guest guest);
    List<Guest> getAllGuests();
    Optional<Guest> getGuestById(int id);
    Guest updateGuest(int id, Guest guest);
    void deleteGuest(int id);
    Optional<Guest> getGuestByPhone(String phone);
    Optional<Guest> getGuestByEmail(String email);
    List<Guest> getGuestsByPhone(String phone);
    List<Guest> getGuestsByEmail(String email);
}
