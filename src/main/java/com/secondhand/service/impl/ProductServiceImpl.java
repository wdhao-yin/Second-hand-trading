package com.secondhand.service.impl;

import com.secondhand.entity.Product;
import com.secondhand.exception.BusinessException;
import com.secondhand.repository.ProductRepository;
import com.secondhand.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public Product createProduct(Product product) {
        product.setStatus("ON_SALE");
        return productRepository.save(product);
    }

    @Override
    public Product updateProduct(Product product) {
        Product existProduct = getProductById(product.getId());
        if (product.getTitle() != null) {
            existProduct.setTitle(product.getTitle());
        }
        if (product.getDescription() != null) {
            existProduct.setDescription(product.getDescription());
        }
        if (product.getPrice() != null) {
            existProduct.setPrice(product.getPrice());
        }
        if (product.getImages() != null) {
            existProduct.setImages(product.getImages());
        }
        if (product.getLocation() != null) {
            existProduct.setLocation(product.getLocation());
        }
        if (product.getStatus() != null) {
            existProduct.setStatus(product.getStatus());
        }
        return productRepository.save(existProduct);
    }

    @Override
    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        product.setStatus("DELETED");
        productRepository.save(product);
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new BusinessException("商品不存在"));
    }

    @Override
    public Page<Product> getProducts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createTime"));
        return productRepository.findByStatus("ON_SALE", pageable);
    }

    @Override
    public Page<Product> getProductsByCategory(Long categoryId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createTime"));
        return productRepository.findByCategoryIdAndStatus(categoryId, "ON_SALE", pageable);
    }

    @Override
    public Page<Product> getUserProducts(Long userId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createTime"));
        return productRepository.findByUserIdAndStatus(userId, "ON_SALE", pageable);
    }

    @Override
    public Page<Product> searchProducts(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createTime"));
        return productRepository.searchByKeyword(keyword, "ON_SALE", pageable);
    }

    @Override
    @Transactional
    public void incrementViewCount(Long id) {
        Product product = getProductById(id);
        product.setViewCount(product.getViewCount() + 1);
        productRepository.save(product);
    }

    @Override
    @Transactional
    public void incrementLikeCount(Long id) {
        Product product = getProductById(id);
        product.setLikeCount(product.getLikeCount() + 1);
        productRepository.save(product);
    }
}
