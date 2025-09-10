package com.vortexu.backendecommercejava.repository;

import com.vortexu.backendecommercejava.entity.ShoppingCartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface ShoppingCartItemRepo extends JpaRepository<ShoppingCartItem, Long> {
    List<ShoppingCartItem> findAllByShoppingCartCartId(long cartId);
    void deleteAllByShoppingCartCartId(long cartId);
}