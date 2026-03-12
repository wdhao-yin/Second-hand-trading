package com.secondhand.controller;

import com.secondhand.common.Result;
import com.secondhand.entity.Product;
import com.secondhand.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public Result<Product> createProduct(@RequestBody Product product) {
        return Result.success(productService.createProduct(product));
    }

    @PutMapping("/{id}")
    public Result<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        product.setId(id);
        return Result.success(productService.updateProduct(product));
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<Product> getProductById(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        productService.incrementViewCount(id);
        return Result.success(product);
    }

    @GetMapping
    public Result<Page<Product>> getProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return Result.success(productService.getProducts(page, size));
    }

    @GetMapping("/category/{categoryId}")
    public Result<Page<Product>> getProductsByCategory(
            @PathVariable Long categoryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return Result.success(productService.getProductsByCategory(categoryId, page, size));
    }

    @GetMapping("/user/{userId}")
    public Result<Page<Product>> getUserProducts(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return Result.success(productService.getUserProducts(userId, page, size));
    }

    @GetMapping("/search")
    public Result<Page<Product>> searchProducts(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return Result.success(productService.searchProducts(keyword, page, size));
    }

    @PostMapping("/{id}/like")
    public Result<Void> likeProduct(@PathVariable Long id) {
        productService.incrementLikeCount(id);
        return Result.success();
    }
}
