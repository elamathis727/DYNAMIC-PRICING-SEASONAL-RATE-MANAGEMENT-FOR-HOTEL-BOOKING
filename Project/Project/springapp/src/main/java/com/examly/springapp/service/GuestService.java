package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import com.examly.springapp.model.Guest;

public interface GuestService {

    Guest createGuest(Guest guest);

    List<Guest> getAllGuests();

    Optional<Guest> getGuestById(Long id);

    Guest updateGuest(Long id, Guest updatedGuest);

    List<Guest> getGuestsByPhone(String phone);

    List<Guest> getGuestsByEmail(String email);
}
