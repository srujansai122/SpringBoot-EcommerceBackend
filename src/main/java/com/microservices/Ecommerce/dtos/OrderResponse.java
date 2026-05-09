package com.microservices.Ecommerce.dtos;

import com.microservices.Ecommerce.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
    Long OrderResponseId;
    BigDecimal totalAmount;
    OrderStatus status;
    List<OrderItemsDTO> orderItems;
    LocalDateTime createdAt;
}
