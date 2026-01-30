package com.example.productservice.DTO;

import java.math.BigDecimal;

public record ProductPatchDto(
        BigDecimal price,
        Integer quantity,
        String category
) {}
