package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.RoomCategory;

public interface RoomCategoryService {

    RoomCategory createCategory(RoomCategory roomCategory);

    List<RoomCategory> getAllCategories();

    Optional<RoomCategory> getCategoryById(Long id);

    Optional<RoomCategory> updateCategory(Long id, RoomCategory updatedCategory);

    void deleteCategory(Long id);

    boolean existsById(Long id);

    Page<RoomCategory> getCategoriesWithPagination(int page, int size);
}
