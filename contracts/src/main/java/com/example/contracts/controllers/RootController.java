package com.example.contracts.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Tag(name = "root", description = "Корневой entry-point (HATEOAS).")
@RequestMapping(path = "/api", produces = MediaType.APPLICATION_JSON_VALUE)
public interface RootController {

    @Operation(summary = "API корень", description = "Ссылки на коллекции и документацию")
    @GetMapping
    RepresentationModel<?> root();
}
