package com.vortexu.backendecommercejava.service.service_interface;

import com.vortexu.backendecommercejava.entity.ShoppingCartItem;
import com.vortexu.backendecommercejava.payload.ShoppingCartItemDto;

import java.util.List;

public interface ShoppingCartItemService {

    ShoppingCartItemDto createShoppingCartItem(ShoppingCartItemDto shoppingCartItemDto);
    List<ShoppingCartItemDto> createShoppingCartWithAllItems(List<ShoppingCartItemDto> shoppingCartItemDtos);
    ShoppingCartItemDto updateShoppingCartItem(ShoppingCartItemDto shoppingCartItemDto);
    void deleteShoppingCartItem(long cartItemId);
    void deleteAllShoppingCartItems(long cartId);
    ShoppingCartItemDto getShoppingCartItem(long cartItemId);
    List<ShoppingCartItemDto> getAllShoppingCartItems(long cartId);
    ShoppingCartItem convertToShoppingCartItem(ShoppingCartItemDto shoppingCartItemDto);
    ShoppingCartItemDto convertToShoppingCartItemDto(ShoppingCartItem shoppingCartItem);
}