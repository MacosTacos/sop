package com.example.contracts.controllers;

import com.example.contracts.dtos.requests.CreateMenuItemRequest;
import com.example.contracts.dtos.responses.MenuItemResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.ResponseEntity;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@Tag(name = "menu-items", description = "Позиции меню")
@RequestMapping(path = "/menu-items")
public interface MenuItemController {

    @Operation(summary = "Создать позицию меню")
    @PostMapping
    ResponseEntity<MenuItemResponse> create(@Valid @RequestBody CreateMenuItemRequest request);

    @Operation(summary = "Получить позицию меню по ID")
    @GetMapping("/{id}")
    MenuItemResponse getById(@PathVariable String id);

    @Operation(summary = "Список позиций меню")
    @GetMapping
    CollectionModel<MenuItemResponse> list();
}