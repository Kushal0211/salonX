package com.project.salx.category.service.impl;

import com.project.salx.category.modal.Category;
import com.project.salx.category.payload.SalonDTO;
import com.project.salx.category.repository.CategoryRepository;
import com.project.salx.category.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Category saveCategory(Category category, SalonDTO salonDTO) {
        Category savedCategory = new Category();
        savedCategory.setName(category.getName());
        savedCategory.setSalonId(salonDTO.getId());
        savedCategory.setImages(category.getImages());
        return categoryRepository.save(savedCategory);
    }

    @Override
    public Set<Category> getAllCategoriesBySalon(Long salonId) {
        return categoryRepository.findBySalonId(salonId);
    }

    @Override
    public Category getCategoryById(Long categoryId) throws Exception {
        Category category = categoryRepository.findById(categoryId).orElse(null);

        if(category!=null){
            return category;
        }
        throw new Exception("User with this id doesnt exists");
    }

    @Override
    public void deleteCategoryById(Long categoryId, Long salonId) throws Exception {
            Category category = getCategoryById(categoryId);
            if(!category.getSalonId().equals(salonId)){
                throw new Exception("You are not allowed to delete this category ");
            }
            categoryRepository.deleteById(categoryId);
    }
}
