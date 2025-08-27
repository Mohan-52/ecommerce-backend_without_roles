package com.mohan.ecommerce_backend.dto.cartItem;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItemResponseDto {
    private Long productId;
    private String productName;
    private double price;
    private int quantity;
    private double totalPrice;
}
