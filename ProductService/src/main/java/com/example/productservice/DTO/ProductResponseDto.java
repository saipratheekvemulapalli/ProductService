package com.example.productservice.DTO;

import java.math.BigDecimal;

public record ProductResponseDto(
        Long id,
        String name,
        BigDecimal price,
        Integer quantity,
        String category
) {}

