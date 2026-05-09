package com.microservices.Ecommerce.dtos;


import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CartItemRequest {
    private Long productId;
    private Integer quantity;
}
