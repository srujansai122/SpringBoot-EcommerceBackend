package com.microservices.Ecommerce.Service;

import com.microservices.Ecommerce.dtos.CartItemRequest;
import com.microservices.Ecommerce.model.CartItem;
import com.microservices.Ecommerce.model.Product;
import com.microservices.Ecommerce.model.User;
import com.microservices.Ecommerce.repository.CartItemRepository;
import com.microservices.Ecommerce.repository.ProductRepository;
import com.microservices.Ecommerce.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CartService {

    @Autowired
    ProductRepository productRepository;

    @Autowired
    CartItemRepository cartItemRepository;

    @Autowired
    UserRepository userRepository;

    public boolean addTocart(String userId, CartItemRequest cartItemRequest){
        Optional<Product> Optionalproduct=productRepository.findById(cartItemRequest.getProductId());

        if(Optionalproduct.isEmpty())
        {
            return  false;
        }

        Product product=Optionalproduct.get();

        if(product.getStockQuantity()< cartItemRequest.getQuantity())
        return  false;

        Optional<User> OptionalUser= userRepository.findById(Long.valueOf(userId));

        if(OptionalUser.isEmpty())
        {
            return  false;
        }

        User user= OptionalUser.get();

        CartItem existing_cartItem =cartItemRepository.findByUserAndProduct(user,product);

        if(existing_cartItem!=null)
        {
            existing_cartItem.setQuantity(existing_cartItem.getQuantity()+ cartItemRequest.getQuantity());
            existing_cartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(existing_cartItem.getQuantity())));
            cartItemRepository.save(existing_cartItem);
        }
        else
        {
            CartItem cartItem=new CartItem();
            cartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(cartItemRequest.getQuantity())));
            cartItem.setUser(user);
            cartItem.setProduct(product);
            cartItem.setQuantity(cartItemRequest.getQuantity());
            cartItemRepository.save(cartItem);
        }
        return true;
    }

    public boolean deleteItemFromCart(String userId, Long productId) {

        Optional<Product> Optionalproduct=productRepository.findById(productId);

        if(Optionalproduct.isEmpty())
        {
            return  false;
        }

        Product product=Optionalproduct.get();


        Optional<User> OptionalUser= userRepository.findById(Long.valueOf(userId));

        if(OptionalUser.isEmpty())
        {
            return  false;
        }

        User user= OptionalUser.get();

        CartItem existing_cartItem =cartItemRepository.findByUserAndProduct(user,product);

        if (existing_cartItem == null) {
            return false;
        }

        cartItemRepository.delete(existing_cartItem);
        return true;
    }

    public List<CartItem> getItemsfromCart(String userId) {
        Optional<User> OptionalUser= userRepository.findById(Long.valueOf(userId));

        if(OptionalUser.isEmpty())
        {
            return List.of();
        }

        User user= OptionalUser.get();

        List<CartItem> cartItems=cartItemRepository.findByUser(user);
        return  cartItems;

    }
}
