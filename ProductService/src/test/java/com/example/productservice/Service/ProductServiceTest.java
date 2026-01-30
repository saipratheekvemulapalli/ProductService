package com.example.productservice.Service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.productservice.DTO.ProductRequestDto;
import com.example.productservice.DTO.ProductResponseDto;
import com.example.productservice.Repository.ProductRepository;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductServiceImpl service;

    @Test
    void shouldCreateProduct() {
        ProductRequestDto dto = new ProductRequestDto(
                "iPhone", BigDecimal.valueOf(1000), 10, "Electronics");

        when(repository.existsByNameAndCategoryAndDeletedFalse(any(), any()))
                .thenReturn(false);

        when(repository.save(any())).thenAnswer(i -> i.getArgument(0));

        ProductResponseDto response = service.create(dto);

        assertEquals("iPhone", response.name());
    }
}

