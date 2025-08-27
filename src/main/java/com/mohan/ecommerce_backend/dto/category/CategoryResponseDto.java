package com.mohan.ecommerce_backend.dto.category;

import lombok.Data;

@Data
public class CategoryResponseDto {
    private Long id;
    private String categoryName;
    private String description;
}
