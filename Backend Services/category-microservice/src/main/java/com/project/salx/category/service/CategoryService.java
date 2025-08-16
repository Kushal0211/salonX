package com.project.salx.category.service;

import com.project.salx.category.modal.Category;
import com.project.salx.category.payload.SalonDTO;

import java.util.Set;

public interface CategoryService {

    Category saveCategory(Category category, SalonDTO salonDTO);

    Set<Category> getAllCategoriesBySalon(Long salonId);

    Category getCategoryById(Long categoryId) throws Exception;

    void deleteCategoryById(Long categoryId, Long salonId) throws Exception;
}
