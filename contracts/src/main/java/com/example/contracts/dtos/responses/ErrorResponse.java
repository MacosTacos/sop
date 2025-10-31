package com.example.contracts.dtos.responses;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(description = "ответ об ошибке")
public record ErrorResponse(
        @Schema(example = "ERROR") String status,
        @Schema(example = "ORDER_NOT_FOUND") String code,
        @Schema(example = "Заказ не найден") String message,
        @Schema(example = "f5c2e2c3-...") String correlationId,
        Instant timestamp,
        @Schema(example = "/orders/123") String path
) {
}
