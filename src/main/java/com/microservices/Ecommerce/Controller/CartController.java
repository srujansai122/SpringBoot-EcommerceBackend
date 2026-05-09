package com.microservices.Ecommerce.Controller;

import com.microservices.Ecommerce.Service.CartService;
import com.microservices.Ecommerce.dtos.CartItemRequest;
import com.microservices.Ecommerce.model.CartItem;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cart")
public class CartController {

    @Autowired
    CartService cartService;

    @PostMapping
    public ResponseEntity<?> addToCart(@RequestHeader("user-Id") String  userId, @RequestBody CartItemRequest cartItemRequest){
        boolean isAdded=cartService.addTocart(userId,cartItemRequest);
        if(isAdded==false)
            return ResponseEntity.badRequest().body("User not found or Product out of stock or product not exists");
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/item/{productId}")
    public ResponseEntity<?>  deleteFromCart(@RequestHeader("user-Id") String  userId,@PathVariable Long productId){
        boolean isdeleted=cartService.deleteItemFromCart(userId,productId);
        if(isdeleted==false)
            return ResponseEntity.notFound().build();
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping
    public ResponseEntity<List<CartItem>>  getItemsfromCart(@RequestHeader("user-Id") String  userId){
         List<CartItem> cartItems=cartService.getItemsfromCart(userId);
        return ResponseEntity.status(HttpStatus.OK).body(cartItems);
    }

}
