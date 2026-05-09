package com.microservices.Ecommerce.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long OrderItemId;

    @ManyToOne
    @JoinColumn(name = "product_id",nullable = false)
    Product product;

    Integer quantity;

    BigDecimal price;

    @ManyToOne
    @JoinColumn(name = "order_id",nullable = false)
    Order order;

}
