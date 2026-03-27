package com.lcdw.electronic.store.electronicstore.services;

import com.lcdw.electronic.store.electronicstore.AddItemToCartRequest;
import com.lcdw.electronic.store.electronicstore.dtos.CartDto;
import com.lcdw.electronic.store.electronicstore.entities.CartItem;

public interface CartService {
    //add item to cart
    //case1:if cart is not there for that user first we create cart and then add product to it
    //case 2;if cart is available then we will add item
    //case 3:if cartitem already exists then quantity increases
    CartDto addItemToCart(String userId, AddItemToCartRequest request);

    //remove item from cart
    void removeItemFromCart(String userId, CartItem cartItem);

    //clear cart
    void clearCart(String userId);

}
