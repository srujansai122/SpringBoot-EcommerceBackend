package com.microservices.Ecommerce.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {
    String name;
    String description;
    BigDecimal price;
    Integer stockQuantity;
    String category;
    String image;
}
