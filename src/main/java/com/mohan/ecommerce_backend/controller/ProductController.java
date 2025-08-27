package com.mohan.ecommerce_backend.controller;

import com.mohan.ecommerce_backend.dto.product.ProductRequestDto;
import com.mohan.ecommerce_backend.dto.product.ProductResponseDto;
import com.mohan.ecommerce_backend.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponseDto> createProduct(@RequestBody ProductRequestDto requestDto){
        return new ResponseEntity<>(productService.createProduct(requestDto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getMyProducts(){
        return ResponseEntity.ok(productService.getProducts());
    }

    @PutMapping("/{prodId}")
    public ResponseEntity<ProductResponseDto> updateProduct(@PathVariable Long prodId,@RequestBody ProductRequestDto requestDto){
        return ResponseEntity.ok(productService.updateProduct(prodId,requestDto));
    }


}
