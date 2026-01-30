package com.example.productservice.DTO;

import java.math.BigDecimal;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProductRequestDto(
        @NotBlank String name,
        @NotNull @Positive BigDecimal price,
        @NotNull @Min(0) Integer quantity,
        @NotBlank String category
) {}
