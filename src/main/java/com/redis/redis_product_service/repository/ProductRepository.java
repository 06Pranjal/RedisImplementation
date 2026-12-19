package com.redis.redis_product_service.repository;

import com.redis.redis_product_service.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
        extends JpaRepository<Product, Long> {
}
