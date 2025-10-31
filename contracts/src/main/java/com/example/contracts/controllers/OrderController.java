package com.example.contracts.controllers;

import com.example.contracts.dtos.Status;
import com.example.contracts.dtos.requests.ChangeStatusRequest;
import com.example.contracts.dtos.requests.CreateOrderRequest;
import com.example.contracts.dtos.responses.OrderResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.ResponseEntity;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@Tag(name = "orders", description = "Заказы")
@RequestMapping(path = "/orders")
public interface OrderController {

    @Operation(summary = "Создать заказ")
    @ApiResponse(responseCode = "201", description = "Создано",
            content = @Content(schema = @Schema(implementation = OrderResponse.class)))
    @PostMapping
    ResponseEntity<OrderResponse> create(@Valid @RequestBody CreateOrderRequest request);

    @Operation(summary = "Получить заказ по ID")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = OrderResponse.class)))
    @GetMapping("/{id}")
    OrderResponse getById(@Parameter(example = "b1f2...") @PathVariable String id);

    @Operation(summary = "Список заказов (опционально по статусу)")
    @GetMapping
    CollectionModel<OrderResponse> list(
            @Parameter(description = "Фильтр по статусу") @RequestParam(required = false) Status status,
            @Parameter(example = "0") @RequestParam(required = false, defaultValue = "0") int offset,
            @Parameter(example = "20") @RequestParam(required = false, defaultValue = "20") int limit
    );

    @Operation(summary = "Сменить статус заказа")
    @PatchMapping(path = "/{id}/status")
    OrderResponse changeStatus(@PathVariable String id, @Valid @RequestBody ChangeStatusRequest request);

    @Operation(summary = "Отменить заказ")
    @PostMapping("/{id}/cancel")
    OrderResponse cancel(@PathVariable String id);
}
