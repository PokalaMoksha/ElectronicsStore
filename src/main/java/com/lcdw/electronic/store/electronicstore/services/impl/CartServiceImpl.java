package com.lcdw.electronic.store.electronicstore.services.impl;

import com.lcdw.electronic.store.electronicstore.AddItemToCartRequest;
import com.lcdw.electronic.store.electronicstore.dtos.CartDto;
import com.lcdw.electronic.store.electronicstore.entities.CartItem;
import com.lcdw.electronic.store.electronicstore.services.CartService;
import org.springframework.stereotype.Service;

@Service
public class CartServiceImpl implements CartService {
    @Override
    public CartDto addItemToCart(String userId, AddItemToCartRequest request) {
        return null;
    }

    @Override
    public void removeItemFromCart(String userId, CartItem cartItem) {

    }

    @Override
    public void clearCart(String userId) {

    }
}
