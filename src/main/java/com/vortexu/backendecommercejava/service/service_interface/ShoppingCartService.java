package com.vortexu.backendecommercejava.service.service_interface;


import com.vortexu.backendecommercejava.entity.ShoppingCart;
import com.vortexu.backendecommercejava.payload.ShoppingCartDto;
import com.vortexu.backendecommercejava.payload.ShoppingCartItemDto;

public interface ShoppingCartService {

    ShoppingCart createCart(ShoppingCartDto shoppingCartDto);
    ShoppingCartDto createCartWithItems(ShoppingCartDto shoppingCartDto);
    ShoppingCartDto addOrUpdateItemInCart(ShoppingCartItemDto shoppingCartItemDto);
    ShoppingCartDto getCart(long customerId);
    void deleteCart(long customerId);
    ShoppingCart convertToShoppingCart(ShoppingCartDto shoppingCartDto);
}