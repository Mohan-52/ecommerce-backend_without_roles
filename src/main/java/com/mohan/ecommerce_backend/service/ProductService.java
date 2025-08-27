package com.mohan.ecommerce_backend.service;

import com.mohan.ecommerce_backend.dto.product.ProductRequestDto;
import com.mohan.ecommerce_backend.dto.product.ProductResponseDto;
import com.mohan.ecommerce_backend.entity.Category;
import com.mohan.ecommerce_backend.entity.Product;
import com.mohan.ecommerce_backend.exception.ResourceAlreadyExistsEx;
import com.mohan.ecommerce_backend.exception.ResourceNotFoundException;
import com.mohan.ecommerce_backend.repository.CategoryRepository;
import com.mohan.ecommerce_backend.repository.ProductRepository;
import com.mohan.ecommerce_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private CategoryRepository categoryRepo;

    public ProductResponseDto createProduct(ProductRequestDto requestDto){

        Category category= categoryRepo.findById(requestDto.getCategoryId())
                .orElseThrow(()-> new ResourceNotFoundException("Category found with id "+requestDto.getCategoryId()));

        Optional<Product> existingProduct=productRepo.findByProductName(requestDto.getProductName());

        if(existingProduct.isPresent()){
            throw new ResourceAlreadyExistsEx("Product with name "+requestDto.getProductName()+" already exists");
        }

        Product product= new Product();
        product.setProductName(requestDto.getProductName());
        product.setCategory(category);
        product.setPrice(requestDto.getPrice());
        product.setQuantity(requestDto.getQuantity());

        Product savedProduct=productRepo.save(product);

        return mapToDto(savedProduct);

    }

    public List<ProductResponseDto> getProducts(){

        return productRepo.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();

    }

    public ProductResponseDto updateProduct(Long productId, ProductRequestDto request){
        Product product=productRepo.findById(productId)
                .orElseThrow(()->new ResourceNotFoundException("Product does not exists with id "+productId));

        Category category=categoryRepo.findById(request.getCategoryId())
                        .orElseThrow(()->new ResourceNotFoundException("Category does not exist with id "+request.getCategoryId()));



        product.setQuantity(request.getQuantity());
        product.setProductName(request.getProductName());
        product.setPrice(request.getPrice());
        product.setCategory(category);

        return mapToDto(productRepo.save(product));

    }



    public ProductResponseDto mapToDto(Product product){
        ProductResponseDto productResponseDto=new ProductResponseDto();
        productResponseDto.setId(product.getId());
        productResponseDto.setProductName(product.getProductName());
        productResponseDto.setPrice(product.getPrice());
        productResponseDto.setQuantity(product.getQuantity());

        return productResponseDto;
    }
}
