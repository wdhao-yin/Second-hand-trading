package com.secondhand.service.impl;

import com.secondhand.entity.Order;
import com.secondhand.entity.Product;
import com.secondhand.exception.BusinessException;
import com.secondhand.repository.OrderRepository;
import com.secondhand.repository.ProductRepository;
import com.secondhand.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    @Transactional
    public Order createOrder(Order order) {
        Product product = productRepository.findById(order.getProductId())
                .orElseThrow(() -> new BusinessException("商品不存在"));
        
        if (!"ON_SALE".equals(product.getStatus())) {
            throw new BusinessException("商品已下架");
        }
        
        if (order.getUserId().equals(product.getUserId())) {
            throw new BusinessException("不能购买自己的商品");
        }
        
        order.setSellerId(product.getUserId());
        order.setPrice(product.getPrice());
        order.setStatus("PENDING");
        
        String orderNo = "ORD" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + 
                         System.currentTimeMillis() % 1000;
        order.setOrderNo(orderNo);
        
        product.setStatus("SOLD");
        productRepository.save(product);
        
        return orderRepository.save(order);
    }

    @Override
    public Order updateOrder(Order order) {
        Order existOrder = getOrderById(order.getId());
        if (order.getAddress() != null) {
            existOrder.setAddress(order.getAddress());
        }
        if (order.getPhone() != null) {
            existOrder.setPhone(order.getPhone());
        }
        if (order.getReceiver() != null) {
            existOrder.setReceiver(order.getReceiver());
        }
        return orderRepository.save(existOrder);
    }

    @Override
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new BusinessException("订单不存在"));
    }

    @Override
    public Page<Order> getUserOrders(Long userId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createTime"));
        return orderRepository.findByUserIdOrderByCreateTimeDesc(userId, pageable);
    }

    @Override
    public Page<Order> getSellerOrders(Long sellerId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createTime"));
        return orderRepository.findBySellerIdOrderByCreateTimeDesc(sellerId, pageable);
    }

    @Override
    @Transactional
    public void cancelOrder(Long id) {
        Order order = getOrderById(id);
        if (!"PENDING".equals(order.getStatus())) {
            throw new BusinessException("订单状态不允许取消");
        }
        order.setStatus("CANCELLED");
        orderRepository.save(order);
        
        Product product = productRepository.findById(order.getProductId()).orElse(null);
        if (product != null) {
            product.setStatus("ON_SALE");
            productRepository.save(product);
        }
    }

    @Override
    @Transactional
    public void completeOrder(Long id) {
        Order order = getOrderById(id);
        if (!"PENDING".equals(order.getStatus())) {
            throw new BusinessException("订单状态不允许完成");
        }
        order.setStatus("COMPLETED");
        orderRepository.save(order);
    }
}
