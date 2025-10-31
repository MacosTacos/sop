package com.example.contracts.dtos.requests;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

@Schema(description = "Запрос на создание заказа")
public record CreateOrderRequest(
        @NotEmpty
        @Valid
        List<Item> items,
        @Schema(description = "Пожелания клиента")
        String customerNote
) {
    @Schema(description = "Позиция и количество")
    public record Item(
            @Schema(description = "ID позиции меню") String menuItemId,
            @Min(1) int qty
    ) {
    }
}
