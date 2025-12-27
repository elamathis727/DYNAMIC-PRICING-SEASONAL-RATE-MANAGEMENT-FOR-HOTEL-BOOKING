package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Guest;
import com.examly.springapp.repository.GuestRepo;

@Service
public class GuestServiceImpl implements GuestService {

    @Autowired
    private GuestRepo guestRepo;

    @Override
    public Guest createGuest(Guest guest) {
        return guestRepo.save(guest);
    }

    @Override
    public List<Guest> getAllGuests() {
        return guestRepo.findAll();
    }

    @Override
    public Optional<Guest> getGuestById(Long id) {
        return guestRepo.findById(id);
    }

    @Override
    public Guest updateGuest(Long id, Guest updatedGuest) {
        updatedGuest.setGuestId(id);
        return guestRepo.save(updatedGuest);
    }

    @Override
    public List<Guest> getGuestsByPhone(String phone) {
        return guestRepo.findByPhone(phone);
    }

    @Override
    public List<Guest> getGuestsByEmail(String email) {
        return guestRepo.findByEmail(email);
    }
}
