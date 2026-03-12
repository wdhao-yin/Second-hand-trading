package com.secondhand.service.impl;

import com.secondhand.entity.Category;
import com.secondhand.exception.BusinessException;
import com.secondhand.repository.CategoryRepository;
import com.secondhand.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Category createCategory(Category category) {
        category.setStatus("ACTIVE");
        return categoryRepository.save(category);
    }

    @Override
    public Category updateCategory(Category category) {
        Category existCategory = getCategoryById(category.getId());
        if (category.getName() != null) {
            existCategory.setName(category.getName());
        }
        if (category.getDescription() != null) {
            existCategory.setDescription(category.getDescription());
        }
        if (category.getIcon() != null) {
            existCategory.setIcon(category.getIcon());
        }
        if (category.getSortOrder() != null) {
            existCategory.setSortOrder(category.getSortOrder());
        }
        if (category.getStatus() != null) {
            existCategory.setStatus(category.getStatus());
        }
        return categoryRepository.save(existCategory);
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = getCategoryById(id);
        category.setStatus("DELETED");
        categoryRepository.save(category);
    }

    @Override
    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new BusinessException("分类不存在"));
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public List<Category> getActiveCategories() {
        return categoryRepository.findByStatusOrderBySortOrderAsc("ACTIVE");
    }
}
