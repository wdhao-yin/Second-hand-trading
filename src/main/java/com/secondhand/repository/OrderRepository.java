package com.secondhand.repository;

import com.secondhand.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    
    Page<Order> findByUserId(String status, Pageable pageable);
    
    Page<Order> findBySellerId(String status, Pageable pageable);
    
    Page<Order> findByUserIdOrderByCreateTimeDesc(Long userId, Pageable pageable);
    
    Page<Order> findBySellerIdOrderByCreateTimeDesc(Long sellerId, Pageable pageable);
    
    List<Order> findByOrderNo(String orderNo);
    
    Page<Order> findByStatus(String status, Pageable pageable);
}
