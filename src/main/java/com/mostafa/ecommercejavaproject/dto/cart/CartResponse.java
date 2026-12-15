package com.mostafa.ecommercejavaproject.dto.cart;

import com.mostafa.ecommercejavaproject.dto.user.UserResponse;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class CartResponse {
    private Integer id;
    private UserResponse user;
    private List<CartItemResponse> cartItems;
    private BigDecimal totalPrice;
}
