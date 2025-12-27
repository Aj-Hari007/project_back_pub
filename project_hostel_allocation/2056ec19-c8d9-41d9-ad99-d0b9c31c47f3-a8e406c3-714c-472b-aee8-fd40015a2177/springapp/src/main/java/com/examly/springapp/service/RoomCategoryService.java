package com.examly.springapp.service;

import com.examly.springapp.model.RoomCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface RoomCategoryService {
    RoomCategory saveRoomCategory(RoomCategory roomCategory);
    List<RoomCategory> getAllRoomCategories();
    Optional<RoomCategory> getRoomCategoryById(int id);
    RoomCategory updateRoomCategory(int id, RoomCategory roomCategory);
    void deleteRoomCategory(int id);
    Page<RoomCategory> getRoomCategoriesWithPagination(Pageable pageable);
}
