package com.secondhand.service;

import com.secondhand.entity.Order;
import org.springframework.data.domain.Page;

public interface OrderService {
    
    Order createOrder(Order order);
    
    Order updateOrder(Order order);
    
    Order getOrderById(Long id);
    
    Page<Order> getUserOrders(Long userId, int page, int size);
    
    Page<Order> getSellerOrders(Long sellerId, int page, int size);
    
    void cancelOrder(Long id);
    
    void completeOrder(Long id);
}
