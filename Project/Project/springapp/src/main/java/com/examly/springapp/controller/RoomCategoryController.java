package com.examly.springapp.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;
@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {
    @Autowired
    private RoomCategoryService roomCategoryService;
    @PostMapping
    public ResponseEntity<RoomCategory> createCategory(
            @RequestBody(required = false) RoomCategory roomCategory) {

        if (roomCategory == null) {
            return ResponseEntity.badRequest().build();
        }
        return new ResponseEntity<>(
                roomCategoryService.createCategory(roomCategory),
                HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<RoomCategory>> getAllCategories() {
        List<RoomCategory> categories = roomCategoryService.getAllCategories();
        if (categories.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(categories);
    }
 
    @GetMapping("/{id}")
public ResponseEntity<Object> getCategoryById(@PathVariable Long id) {

    return roomCategoryService.getCategoryById(id)
            .<ResponseEntity<Object>>map(ResponseEntity::ok)
            .orElse(ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Room category not found"));
}

    @PutMapping("/{id}")
    public ResponseEntity<RoomCategory> updateCategory(
            @PathVariable Long id,
            @RequestBody RoomCategory updatedCategory) {

        return roomCategoryService.updateCategory(id, updatedCategory)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {

        if (!roomCategoryService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        roomCategoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }
       @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<RoomCategory>> getRoomCategoriesWithPagination(
            @PathVariable int page,
            @PathVariable int size) {

        return ResponseEntity.ok(
                roomCategoryService.getCategoriesWithPagination(page, size));
    }

    @GetMapping("/paged")
    public ResponseEntity<Page<RoomCategory>> getCategoriesPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Page<RoomCategory> result =
                roomCategoryService.getCategoriesWithPagination(page, size);

        if (result.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(result);
    }
}



