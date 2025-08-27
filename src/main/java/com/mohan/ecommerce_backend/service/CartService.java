package com.mohan.ecommerce_backend.service;

import com.mohan.ecommerce_backend.dto.cartItem.CartItemResponseDto;
import com.mohan.ecommerce_backend.entity.Cart;
import com.mohan.ecommerce_backend.entity.CartItem;
import com.mohan.ecommerce_backend.entity.Product;
import com.mohan.ecommerce_backend.entity.User;
import com.mohan.ecommerce_backend.exception.ResourceNotFoundException;
import com.mohan.ecommerce_backend.repository.CartItemRepository;
import com.mohan.ecommerce_backend.repository.CartRepository;
import com.mohan.ecommerce_backend.repository.ProductRepository;
import com.mohan.ecommerce_backend.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {
    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private CartItemRepository cartItemRepo;

    public CartItemResponseDto mapToDto(CartItem cartItem){
        return new CartItemResponseDto(
                cartItem.getProduct().getId(),
                cartItem.getProduct().getProductName(),
                cartItem.getProduct().getPrice(),
                cartItem.getQuantity(),
                cartItem.getProduct().getPrice() * cartItem.getQuantity()
        );
    }

    private User getCurrentUser(){
        String email= SecurityContextHolder.getContext().getAuthentication().getName();

        return userRepo.findByEmail(email)
                .orElseThrow(()-> new ResourceNotFoundException("User not found"));
    }

    public Cart getCart(){
        User user= getCurrentUser();
        Cart userCart= cartRepository.findByUser(user)
                .orElseThrow(()-> new ResourceNotFoundException("Cart not found exception"));

        return userCart;
    }

    public CartItemResponseDto addProductToCart(Long productId, int quantity){
        Cart cart=getCart();

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

       CartItem cartItem=cartItemRepo.findByCartIdAndProductId(cart.getId(),product.getId())
               .orElse(new CartItem(null,quantity,cart,product));

       if(cartItem.getId()!=null){
           cartItem.setQuantity(cartItem.getQuantity()+quantity);
       }

       return mapToDto(cartItemRepo.save(cartItem));

    }

    @Transactional
    public void removeProductFromCart(Long productId){
        User user = getCurrentUser();

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));

        CartItem cartItem = cartItemRepo.findByCartIdAndProductId(cart.getId(), productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found in cart"));

        cartItemRepo.delete(cartItem);

    }

    public List<CartItemResponseDto> getCartItems() {
        User user = getCurrentUser();
        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));

        return cartItemRepo.findByCartId(cart.getId())
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Transactional
    public void clearCart() {
        User user = getCurrentUser();
        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));

        cartItemRepo.deleteAll(cart.getCartItems());

        cart.getCartItems().clear();
    }

}
