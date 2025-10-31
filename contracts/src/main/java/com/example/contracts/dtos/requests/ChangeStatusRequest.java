package com.example.contracts.dtos.requests;

import com.example.contracts.dtos.Status;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Запрос на смену статуса заказа")
public record ChangeStatusRequest(
        @NotNull Status newStatus
) {}
