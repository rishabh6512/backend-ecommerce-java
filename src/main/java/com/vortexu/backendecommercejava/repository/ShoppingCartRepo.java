package com.vortexu.backendecommercejava.repository;

import com.vortexu.backendecommercejava.entity.ShoppingCart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface ShoppingCartRepo extends JpaRepository<ShoppingCart, Long> {

    Optional<ShoppingCart> findByCustomer_CustomerId(long customerId);

    void deleteByCustomer_CustomerId(long customerId);

}