package com.microservices.Ecommerce.Controller;

import com.microservices.Ecommerce.Service.OrderService;
import com.microservices.Ecommerce.dtos.OrderResponse;
import com.microservices.Ecommerce.model.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/order")
public class OrderController {

    @Autowired
    OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> placeOrder(@RequestHeader("user-Id") String  userId){

        Optional<OrderResponse> orderResponse= orderService.placeOrder(userId);

        if(orderResponse.isPresent())
            return ResponseEntity.status(HttpStatus.CREATED).body(orderResponse.get());

        return ResponseEntity.badRequest().build();

//        above (if) can be replaced with below
//        return orderResponse.map(response -> ResponseEntity.status(HttpStatus.CREATED).body(response)).orElseGet(() -> ResponseEntity.badRequest().build());


    }

}
