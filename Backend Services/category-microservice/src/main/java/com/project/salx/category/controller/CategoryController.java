package com.project.salx.category.controller;


import com.project.salx.category.modal.Category;
import com.project.salx.category.payload.SalonDTO;

import com.project.salx.category.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/category")
public class CategoryController {

    @Autowired
    public CategoryService categoryService;


    @GetMapping("/salon/{salonId}")
    public ResponseEntity<Set<Category>> getAllCategoryBySalon(@PathVariable Long salonId){
        Set<Category> setOfSalons = categoryService.getAllCategoriesBySalon(salonId);
        return ResponseEntity.ok(setOfSalons);
    }


    @GetMapping("{categoryId}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long categoryId) throws Exception {
        Category category = categoryService.getCategoryById(categoryId);
        return ResponseEntity.ok(category);
    }


}
