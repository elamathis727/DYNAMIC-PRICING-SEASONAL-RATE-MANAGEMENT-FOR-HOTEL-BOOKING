package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import com.examly.springapp.model.Room;

public interface RoomService {

    Room createRoom(Room room);

    List<Room> getAllRooms();

    Optional<Room> getRoomById(Long roomId);

    Room updateRoom(Long roomId, Room updatedRoom);

    List<Room> getRoomsByCategoryName(String categoryName);

    List<Room> getRoomsByNumber(String roomNumber);
}
