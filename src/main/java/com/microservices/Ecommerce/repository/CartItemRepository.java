package com.microservices.Ecommerce.repository;

import com.microservices.Ecommerce.model.CartItem;
import com.microservices.Ecommerce.model.Product;
import com.microservices.Ecommerce.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem,Long> {
    @Query("SELECT ci FROM CartItem ci WHERE ci.user = ?1 AND ci.product = ?2")
    CartItem findByUserAndProduct(User user, Product product);

    List<CartItem> findByUser(User user);

    void deleteByUser(User user);
}
