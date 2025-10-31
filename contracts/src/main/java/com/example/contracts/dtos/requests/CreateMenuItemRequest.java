package com.example.contracts.dtos.requests;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Создание позиции меню.")
public record CreateMenuItemRequest(
        @NotBlank String name,
        @Min(0) long price,
        boolean available
) {
}
