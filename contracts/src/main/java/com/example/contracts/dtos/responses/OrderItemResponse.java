package com.example.contracts.dtos.responses;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Строка заказа")
public record OrderItemResponse(
        @Schema(description = "ID позиции меню")
        String menuItemId,
        @Schema(description = "Наименование позиции")
        String name,
        @Schema(description = "Цена единицы (в копейках)")
        long unitPrice,
        @Schema(description = "Количество")
        int qty,
        @Schema(description = "Сумма по строке (qty*unitPrice)")
        long lineTotal
) {}
