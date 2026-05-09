package com.microservices.Ecommerce.repository;

import com.microservices.Ecommerce.dtos.ProductResponse;
import com.microservices.Ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {
    @Query("SELECT p FROM Product p WHERE p.active = true")
    List<Product> findByActiveTrue();

    @Query("SELECT p FROM Product p WHERE p.active=true AND p.stockQuantity>0 AND  LOWER(p.name) LIKE ?1")
    List<Product> searchByKeyword(String s);
}
