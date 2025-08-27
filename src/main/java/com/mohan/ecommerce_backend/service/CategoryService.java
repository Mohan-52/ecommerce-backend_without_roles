package com.mohan.ecommerce_backend.service;

import com.mohan.ecommerce_backend.dto.category.CategoryRequestDto;
import com.mohan.ecommerce_backend.dto.category.CategoryResponseDto;
import com.mohan.ecommerce_backend.entity.Category;
import com.mohan.ecommerce_backend.exception.ResourceAlreadyExistsEx;
import com.mohan.ecommerce_backend.exception.ResourceNotFoundException;
import com.mohan.ecommerce_backend.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepo;

    public CategoryResponseDto mapToDto(Category category){
        CategoryResponseDto responseDto=new CategoryResponseDto();
        responseDto.setId(category.getId());
        responseDto.setCategoryName(category.getCategoryName());
        responseDto.setDescription(category.getDescription());

        return responseDto;
    }

    public CategoryResponseDto createCategory(CategoryRequestDto requestDto){
        Optional<Category> existingCategory=categoryRepo.findByCategoryName(requestDto.getCategoryName());

        if(existingCategory.isPresent()){
            throw new ResourceAlreadyExistsEx("Category with name "+requestDto.getCategoryName()+" already exists");
        }

        Category category=new Category();
        category.setCategoryName(requestDto.getCategoryName());
        category.setDescription(requestDto.getDescription());

        Category savedCategory=categoryRepo.save(category);

        return mapToDto(savedCategory);

    }

    public CategoryResponseDto updateCategory(Long id, CategoryRequestDto requestDto) {
        Category category = categoryRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category with id " + id + " not found"));

        category.setCategoryName(requestDto.getCategoryName());
        category.setDescription(requestDto.getDescription());

        Category updated = categoryRepo.save(category);
        return mapToDto(updated);
    }

    public List<CategoryResponseDto> getAllCategories() {
        return categoryRepo.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    public CategoryResponseDto getCategoryById(Long id) {
        Category category = categoryRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category with id " + id + " not found"));
        return mapToDto(category);
    }

    public void deleteCategory(Long id) {
        Category category = categoryRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category with id " + id + " not found"));

        categoryRepo.delete(category);
    }
}
