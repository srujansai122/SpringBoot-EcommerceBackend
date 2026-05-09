package com.microservices.Ecommerce.Service;

import com.microservices.Ecommerce.OrderStatus;
import com.microservices.Ecommerce.dtos.OrderItemsDTO;
import com.microservices.Ecommerce.dtos.OrderResponse;
import com.microservices.Ecommerce.model.CartItem;
import com.microservices.Ecommerce.model.Order;
import com.microservices.Ecommerce.model.OrderItem;
import com.microservices.Ecommerce.model.User;
import com.microservices.Ecommerce.repository.CartItemRepository;
import com.microservices.Ecommerce.repository.OrderRepository;
import com.microservices.Ecommerce.repository.ProductRepository;
import com.microservices.Ecommerce.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    @Autowired
    OrderRepository orderRepository;

    @Autowired
    ProductRepository productRepository;

    @Autowired
    CartItemRepository cartItemRepository;

    @Autowired
    UserRepository userRepository;

    @Transactional
    public Optional<OrderResponse> placeOrder(String userId) {
        Optional<User> OptionalUser= userRepository.findById(Long.valueOf(userId));

        if(OptionalUser.isEmpty())
        {
            return Optional.empty();
        }

        User user= OptionalUser.get();

        List<CartItem> cartItems=cartItemRepository.findByUser(user);

        if(cartItems.isEmpty())
            return Optional.empty();


        BigDecimal totalPrice = cartItems.stream()
                .map(cartItem -> cartItem.getPrice())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order =new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.CONFIRMED);
        order.setTotalAmount(totalPrice);

        List<OrderItem> orderItems= cartItems.stream().map(cartItem -> {
            OrderItem orderItem= new OrderItem();
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setPrice(cartItem.getPrice());
            orderItem.setOrder(order);
            return orderItem;
        }).toList();

        order.setOrderItems(orderItems);

        Order savedOrder=orderRepository.save(order);

        // clearing cart
        cartItemRepository.deleteByUser(user);


        List<OrderItemsDTO> orderItemsDTOS= order.getOrderItems().stream().map(orderItem -> {
            OrderItemsDTO orderItemDTO=new OrderItemsDTO();
            orderItemDTO.setId(orderItem.getOrderItemId());
            orderItemDTO.setPrice(orderItem.getPrice());
            orderItemDTO.setQuantity(orderItem.getQuantity());
            orderItemDTO.setProductId(orderItem.getProduct().getProductId());
            return orderItemDTO;
        }).toList();

        OrderResponse orderResponse=new OrderResponse(
                order.getOrderId(),
                order.getTotalAmount(),
                order.getStatus(),
                orderItemsDTOS,
                order.getCreatedAt()
        );

        return Optional.of(orderResponse);
    }
}
