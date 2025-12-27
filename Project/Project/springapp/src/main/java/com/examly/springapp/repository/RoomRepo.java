package com.examly.springapp.repository;

import com.examly.springapp.model.Room;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepo extends JpaRepository<Room, Long> {
    List<Room> findByRoomNumber(String roomNumber);
    List<Room> findByRoomCategory_CategoryName(String categoryName);

}
