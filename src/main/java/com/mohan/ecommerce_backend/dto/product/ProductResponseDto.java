package com.mohan.ecommerce_backend.dto.product;

import lombok.Data;

@Data
public class ProductResponseDto {
    private Long id;
    private String productName;
    private int quantity;
    private double price;
}
