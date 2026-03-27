package com.lcdw.electronic.store.electronicstore.dtos;

import com.lcdw.electronic.store.electronicstore.entities.Cart;
import com.lcdw.electronic.store.electronicstore.entities.Product;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartItemDto {
    private int cartItemId;
    private Product product;
    private int quantity;
    private int totalPrice;
    private Cart cart;

}
