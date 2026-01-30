package com.example.productservice.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.productservice.DTO.ProductPatchDto;
import com.example.productservice.DTO.ProductRequestDto;
import com.example.productservice.DTO.ProductResponseDto;

/**
 * Product service interface.
 */
public interface ProductService {

    ProductResponseDto create(ProductRequestDto dto);

    ProductResponseDto getById(Long id);

    Page<ProductResponseDto> getAll(Pageable pageable, String category);

    ProductResponseDto update(Long id, ProductRequestDto dto);

    ProductResponseDto patch(Long id, ProductPatchDto dto);

    void delete(Long id);
}

