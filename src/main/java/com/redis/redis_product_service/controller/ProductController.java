package com.redis.redis_product_service.controller;




import com.redis.redis_product_service.dto.ProductRequest;
import com.redis.redis_product_service.dto.ProductResponse;
import com.redis.redis_product_service.service.ProductService;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
    private final CacheManager cacheManager;

    public ProductController(
            ProductService productService,
            CacheManager cacheManager) {
        this.productService = productService;
        this.cacheManager = cacheManager;
    }

    // Create product
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse createProduct(
            @RequestBody ProductRequest request) {

        return productService.createProduct(request);
    }

    // Get all products
    @GetMapping
    public List<ProductResponse> getAllProducts() {

        return productService.getAllProducts();
    }

    // Get product by ID
    @GetMapping("/{id}")
    public ProductResponse getProductById(@PathVariable Long id) {

        Cache cache = cacheManager.getCache("products");

        if (cache != null && cache.get(id) != null) {
            System.out.println("CACHE HIT: Fetching product from Redis...");
        } else {
            System.out.println("CACHE MISS: Fetching product from MySQL...");
        }

        return productService.getProductById(id);
    }

    // Update product
    @PutMapping("/{id}")
    public ProductResponse updateProduct(
            @PathVariable Long id,
            @RequestBody ProductRequest request) {

        return productService.updateProduct(id, request);
    }

    // Delete product
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Long id) {

        productService.deleteProduct(id);
    }
}
