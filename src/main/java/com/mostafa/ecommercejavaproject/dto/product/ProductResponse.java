package com.mostafa.ecommercejavaproject.dto.product;

import com.mostafa.ecommercejavaproject.dto.category.CategoryResponse;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductResponse {
    private Integer id;
    private String name;
    private CategoryResponse category;
    private BigDecimal price;
}
