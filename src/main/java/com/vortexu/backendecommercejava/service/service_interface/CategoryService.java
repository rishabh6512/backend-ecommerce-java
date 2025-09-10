package com.vortexu.backendecommercejava.service.service_interface;

import com.vortexu.backendecommercejava.entity.Category;
import com.vortexu.backendecommercejava.payload.CategoryDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CategoryService {

    CategoryDto createCategory(CategoryDto categoryDto);

    CategoryDto updateCategory(CategoryDto categoryDto , Long categoryId);

    List<CategoryDto> getAllParentCategories();

    Page<CategoryDto> getAllParentCategoriesByPage(int page, int size, String sortBy, String sortOrder);

    List<CategoryDto> getAllCategories();

    CategoryDto getCategoryById(Long categoryId);

    Page<CategoryDto> getAllCategoriesByPage(int page, int size, String sortBy, String sortOrder);

    void deleteCategory(Long categoryId);

    Long getTotalCategoriesCount();

    CategoryDto convertToDto(Category category);

    Category convertToEntity(CategoryDto categoryDto);

}