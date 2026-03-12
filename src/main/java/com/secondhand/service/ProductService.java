package com.secondhand.service;

import com.secondhand.entity.Product;
import org.springframework.data.domain.Page;

public interface ProductService {
    
    Product createProduct(Product product);
    
    Product updateProduct(Product product);
    
    void deleteProduct(Long id);
    
    Product getProductById(Long id);
    
    Page<Product> getProducts(int page, int size);
    
    Page<Product> getProductsByCategory(Long categoryId, int page, int size);
    
    Page<Product> getUserProducts(Long userId, int page, int size);
    
    Page<Product> searchProducts(String keyword, int page, int size);
    
    void incrementViewCount(Long id);
    
    void incrementLikeCount(Long id);
}
