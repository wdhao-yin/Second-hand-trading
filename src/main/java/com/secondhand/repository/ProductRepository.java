package com.secondhand.repository;

import com.secondhand.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    Page<Product> findByStatus(String status, Pageable pageable);
    
    Page<Product> findByCategoryIdAndStatus(Long categoryId, String status, Pageable pageable);
    
    Page<Product> findByUserIdAndStatus(Long userId, String status, Pageable pageable);
    
    @Query("SELECT p FROM Product p WHERE p.status = :status AND (p.title LIKE %:keyword% OR p.description LIKE %:keyword%)")
    Page<Product> searchByKeyword(@Param("keyword") String keyword, @Param("status") String status, Pageable pageable);
    
    List<Product> findByCategoryIdAndStatus(Long categoryId, String status);
    
    @Query("SELECT p FROM Product p WHERE p.status = 'ON_SALE' ORDER BY p.viewCount DESC")
    List<Product> findTopByViewCount(Pageable pageable);
    
    @Query("SELECT p FROM Product p WHERE p.status = 'ON_SALE' ORDER BY p.likeCount DESC")
    List<Product> findTopByLikeCount(Pageable pageable);
}
