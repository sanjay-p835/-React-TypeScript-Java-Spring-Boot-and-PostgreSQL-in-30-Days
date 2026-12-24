package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoryCreateDto(
        @NotBlank(message = "Category name is required")
        String name
) {}
