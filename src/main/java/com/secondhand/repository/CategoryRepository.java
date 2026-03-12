package com.secondhand.repository;

import com.secondhand.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    
    List<Category> findByStatus(String status);
    
    List<Category> findByStatusOrderBySortOrderAsc(String status);
}
