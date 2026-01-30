package com.example.productservice.Mapper;

import com.example.productservice.DTO.ProductPatchDto;
import com.example.productservice.DTO.ProductRequestDto;
import com.example.productservice.DTO.ProductResponseDto;
import com.example.productservice.Entity.Product;

public final class ProductMapper {

    private ProductMapper() {}

    public static Product toEntity(ProductRequestDto dto) {
        Product product = new Product();
        product.setName(dto.name());
        product.setPrice(dto.price());
        product.setQuantity(dto.quantity());
        product.setCategory(dto.category());
        
        return product;
    }

    public static ProductResponseDto toDto(Product product) {
        return new ProductResponseDto(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getQuantity(),
                product.getCategory()
        );
    }

    public static void update(Product product, ProductRequestDto dto) {
        product.setName(dto.name());
        product.setPrice(dto.price());
        product.setQuantity(dto.quantity());
        product.setCategory(dto.category());
    }

    public static void patch(Product product, ProductPatchDto dto) {
        if (dto.price() != null) product.setPrice(dto.price());
        if (dto.quantity() != null) product.setQuantity(dto.quantity());
        if (dto.category() != null) product.setCategory(dto.category());
    }
}
