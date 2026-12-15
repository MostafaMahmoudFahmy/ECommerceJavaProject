package com.mostafa.ecommercejavaproject.dto.cart;

import com.mostafa.ecommercejavaproject.dto.product.ProductResponse;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class CartItemResponse {
    private ProductResponse product;
    private Integer quantity;
    private LocalDateTime addedAt;
    private BigDecimal lineTotal;
}
