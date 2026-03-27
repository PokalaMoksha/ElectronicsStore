package com.lcdw.electronic.store.electronicstore.dtos;

import com.lcdw.electronic.store.electronicstore.entities.CartItem;
import com.lcdw.electronic.store.electronicstore.entities.User;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartDto {
    private int cartId;
    private Date createdDate;
    private UserDTO user;
    private List<CartItemDto> items=new ArrayList<>();
}
