package com.example.inventory.service;

import com.example.inventory.dto.CategoryCreateDto;
import com.example.inventory.dto.CategoryResponseDto;
import com.example.inventory.entity.Category;
import com.example.inventory.exception.ResourceNotFoundException;
import com.example.inventory.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public CategoryResponseDto createCategory(CategoryCreateDto dto) {
        Category category = new Category();
        category.setName(dto.name());
        Category saved = categoryRepository.save(category);
        return toResponseDto(saved);
    }

    public List<CategoryResponseDto> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    public CategoryResponseDto getCategoryById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
        return toResponseDto(category);
    }

    public CategoryResponseDto updateCategory(Long id, CategoryCreateDto dto) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
        category.setName(dto.name());
        Category updated = categoryRepository.save(category);
        return toResponseDto(updated);
    }

    public void deleteCategory(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
        categoryRepository.delete(category);
    }

    private CategoryResponseDto toResponseDto(Category category) {
        return new CategoryResponseDto(category.getId(), category.getName());
    }
}
