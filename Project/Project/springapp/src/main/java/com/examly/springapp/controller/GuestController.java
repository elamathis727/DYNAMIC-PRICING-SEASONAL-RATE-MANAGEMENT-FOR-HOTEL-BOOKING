package com.examly.springapp.controller;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Guest;
import com.examly.springapp.service.GuestService;
@RestController
@RequestMapping("/api/guests")
public class GuestController {
    @Autowired
    private GuestService guestService;
    @PostMapping
    public ResponseEntity<Guest> create(
        @RequestBody(required = false) Guest guest) {
        if (guest == null) {
            return ResponseEntity.badRequest().build();
        }
        return new ResponseEntity<>(
                guestService.createGuest(guest),HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<Guest>> getAll() {
        List<Guest> guests = guestService.getAllGuests();
        if (guests.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
      return ResponseEntity.ok(guests);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Guest> getById(@PathVariable Long id) {
        return guestService.getGuestById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/{id}")
    public ResponseEntity<Guest> updateGuest(@PathVariable Long id,@RequestBody Guest updatedGuest) {
        Optional<Guest> existing = guestService.getGuestById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(
                guestService.updateGuest(id, updatedGuest));
    }
    @GetMapping("/phone/{phone}")
    public ResponseEntity<?> getGuestsByPhone(@PathVariable String phone) {
        List<Guest> guests =
                guestService.getGuestsByPhone(phone);
        if (guests.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("No guest found with phone: " + phone);
        }

        return ResponseEntity.ok(guests);
    }
    @GetMapping("/email/{email}")
    public ResponseEntity<List<Guest>> getGuestsByEmail(@PathVariable String email) {
        List<Guest> guests = guestService.getGuestsByEmail(email);
        if (guests.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(guests);
    }
}
