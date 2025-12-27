package com.examly.springapp.controller;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Room;
import com.examly.springapp.service.RoomService;
@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    @Autowired
    private RoomService roomService;
    @PostMapping
    public ResponseEntity<Room> create(@RequestBody(required = false) Room room) {
        if (room == null) {
            return ResponseEntity.badRequest().build();
        }
        return new ResponseEntity<>(roomService.createRoom(room), HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<Room>> getAll() {
        List<Room> rooms = roomService.getAllRooms();
        if (rooms.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(rooms);
    }
    @GetMapping("/{roomId}")
    public ResponseEntity<Room> getById(@PathVariable Long roomId) {
        return roomService.getRoomById(roomId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/{roomId}")
    public ResponseEntity<Room> updateRoom(
            @PathVariable Long roomId,
            @RequestBody Room updatedRoom) {
        Optional<Room> existing = roomService.getRoomById(roomId);
        if (existing.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(roomService.updateRoom(roomId, updatedRoom));
    }
    @GetMapping("/category/{categoryName}")
    public ResponseEntity<?> getRoomsByCategoryName(
            @PathVariable String categoryName) {
        List<Room> rooms = roomService.getRoomsByCategoryName(categoryName);
        if (rooms.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(rooms);
    }
    @GetMapping("/number/{roomNumber}")
    public ResponseEntity<?> getRoomByNumber(@PathVariable String roomNumber) {
        List<Room> rooms = roomService.getRoomsByNumber(roomNumber);
        if (rooms.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND) .body("No room found with number: " + roomNumber);
        }
      return ResponseEntity.ok(rooms);
    }
}
