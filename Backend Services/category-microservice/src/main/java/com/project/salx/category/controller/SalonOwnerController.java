package com.project.salx.category.controller;


import com.project.salx.category.modal.Category;
import com.project.salx.category.payload.SalonDTO;
import com.project.salx.category.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/category/salon")
public class SalonOwnerController {

    @Autowired
    public CategoryService categoryService;


    @PostMapping()
    public ResponseEntity<Category> createCategory(@RequestBody Category category){
        SalonDTO salonDTO = new SalonDTO();
        salonDTO.setId(1L);

        Category savedCategory = categoryService.saveCategory(category,salonDTO);
        return ResponseEntity.ok(savedCategory);
    }

    @DeleteMapping("{categoryId}")
    public ResponseEntity<String> deleteCategoryById(@PathVariable Long categoryId) throws Exception {

        SalonDTO salonDTO = new SalonDTO();
        salonDTO.setId(1L);
        categoryService.deleteCategoryById(categoryId,salonDTO.getId());
        return ResponseEntity.ok("Category deleted successfully");
    }
}
