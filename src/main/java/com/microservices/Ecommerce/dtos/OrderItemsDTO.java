package com.microservices.Ecommerce.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemsDTO {
    Long id;
    Long productId;
    Integer quantity;
    BigDecimal price;
}
