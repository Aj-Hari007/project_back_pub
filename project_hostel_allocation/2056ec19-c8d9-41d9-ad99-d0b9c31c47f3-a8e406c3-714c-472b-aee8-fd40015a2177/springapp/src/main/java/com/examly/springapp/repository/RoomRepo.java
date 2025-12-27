package com.examly.springapp.repository;

import com.examly.springapp.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface RoomRepo extends JpaRepository<Room, Integer> {
    Optional<Room> findByRoomNumber(String roomNumber);
    List<Room> findAllByRoomNumber(String roomNumber);
    
    @Query("SELECT r FROM Room r WHERE r.roomCategory.categoryName = :categoryName")
    List<Room> findByRoomCategoryCategoryName(@Param("categoryName") String categoryName);
}
