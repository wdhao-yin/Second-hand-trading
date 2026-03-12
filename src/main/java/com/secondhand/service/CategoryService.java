package com.secondhand.service;

import com.secondhand.entity.Category;

import java.util.List;

public interface CategoryService {
    
    Category createCategory(Category category);
    
    Category updateCategory(Category category);
    
    void deleteCategory(Long id);
    
    Category getCategoryById(Long id);
    
    List<Category> getAllCategories();
    
    List<Category> getActiveCategories();
}
