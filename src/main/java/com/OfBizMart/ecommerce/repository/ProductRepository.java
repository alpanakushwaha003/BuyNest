package com.OfBizMart.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.OfBizMart.ecommerce.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
