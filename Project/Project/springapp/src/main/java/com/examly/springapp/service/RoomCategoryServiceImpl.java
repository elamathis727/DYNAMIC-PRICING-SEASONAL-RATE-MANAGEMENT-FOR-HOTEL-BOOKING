package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService {

    @Autowired
    private RoomCategoryRepo roomCategoryRepo;

    @Override
    public RoomCategory createCategory(RoomCategory roomCategory) {
        return roomCategoryRepo.save(roomCategory);
    }

    @Override
    public List<RoomCategory> getAllCategories() {
        return roomCategoryRepo.findAll();
    }

    @Override
    public Optional<RoomCategory> getCategoryById(Long id) {
        return roomCategoryRepo.findById(id);
    }

    @Override
    public Optional<RoomCategory> updateCategory(Long id, RoomCategory updatedCategory) {
        Optional<RoomCategory> existing = roomCategoryRepo.findById(id);
        if (existing.isEmpty()) {
            return Optional.empty();
        }
        updatedCategory.setCategoryId(id);
        return Optional.of(roomCategoryRepo.save(updatedCategory));
    }

    @Override
    public void deleteCategory(Long id) {
        roomCategoryRepo.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return roomCategoryRepo.existsById(id);
    }

    @Override
    public Page<RoomCategory> getCategoriesWithPagination(int page, int size) {
        return roomCategoryRepo.findAll(PageRequest.of(page, size));
    }
}
