package com.examly.springapp.controller;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {
    
    @Autowired
    private RoomCategoryService roomCategoryService;
    
    @PostMapping
    public ResponseEntity<?> createCategory(@RequestBody RoomCategory roomCategory) {
        if (roomCategory == null || roomCategory.getCategoryName() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        RoomCategory saved = roomCategoryService.saveRoomCategory(roomCategory);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    
    @GetMapping
    public ResponseEntity<?> getAllCategories() {
        List<RoomCategory> categories = roomCategoryService.getAllRoomCategories();
        if (categories.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(categories);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable int id) {
        Optional<RoomCategory> category = roomCategoryService.getRoomCategoryById(id);
        if (category.isPresent()) {
            return ResponseEntity.ok(category.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Room category not found");
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable int id, @RequestBody RoomCategory roomCategory) {
        RoomCategory updated = roomCategoryService.updateRoomCategory(id, roomCategory);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable int id) {
        roomCategoryService.deleteRoomCategory(id);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<RoomCategory>> getRoomCategoriesWithPagination(
            @PathVariable int page, 
            @PathVariable int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("categoryId"));
        Page<RoomCategory> categories = roomCategoryService.getRoomCategoriesWithPagination(pageable);
        return ResponseEntity.ok(categories);
    }
}
