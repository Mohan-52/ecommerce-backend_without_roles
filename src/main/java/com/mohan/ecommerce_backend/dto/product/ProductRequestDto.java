package com.mohan.ecommerce_backend.dto.product;

import lombok.Data;

@Data
public class ProductRequestDto {
    private Long categoryId;
    private String productName;
    private double price;
    private int quantity;
}
