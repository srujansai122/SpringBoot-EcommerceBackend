package com.microservices.Ecommerce.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class ProductResponse {
    Long productId;
    String name;
    String description;
    BigDecimal price;
    Integer stockQuantity;
    String category;
    String image;
    Boolean active;
}
