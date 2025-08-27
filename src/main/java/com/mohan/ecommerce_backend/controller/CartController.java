package com.mohan.ecommerce_backend.controller;

import com.mohan.ecommerce_backend.dto.cartItem.CartItemResponseDto;
import com.mohan.ecommerce_backend.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping("/add/{productId}")
    public CartItemResponseDto addToCart(@PathVariable Long productId, @RequestParam int quantity) {
        return cartService.addProductToCart(productId, quantity);
    }

    @DeleteMapping("/remove/{productId}")
    public void removeFromCart(@PathVariable Long productId) {
        cartService.removeProductFromCart(productId);
    }

    @GetMapping("/items")
    public List<CartItemResponseDto> getCartItems() {
        return cartService.getCartItems();
    }

    @DeleteMapping("/clear")
    public void clearCart() {
        cartService.clearCart();
    }
}
