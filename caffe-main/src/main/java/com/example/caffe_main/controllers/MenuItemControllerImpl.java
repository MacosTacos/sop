package com.example.caffe_main.controllers;

import com.example.caffe_main.services.MenuItemService;
import com.example.contracts.controllers.MenuItemController;
import com.example.contracts.dtos.requests.CreateMenuItemRequest;
import com.example.contracts.dtos.responses.MenuItemResponse;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.Link;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
public class MenuItemControllerImpl implements MenuItemController {

    private final MenuItemService menuItemService;

    public MenuItemControllerImpl(MenuItemService menuItemService) {
        this.menuItemService = menuItemService;
    }

    @Override
    public ResponseEntity<MenuItemResponse> create(CreateMenuItemRequest request) {
        MenuItemResponse created = menuItemService.create(request);
        addMenuItemLinks(created);
        Link self = created.getRequiredLink("self");
        return ResponseEntity.created(URI.create(self.getHref())).body(created);
    }

    @Override
    public MenuItemResponse getById(String id) {
        MenuItemResponse item = menuItemService.getById(id);
        addMenuItemLinks(item);
        return item;
    }

    @Override
    public CollectionModel<MenuItemResponse> list() {
        List<MenuItemResponse> items = menuItemService.list();
        items.forEach(this::addMenuItemLinks);
        CollectionModel<MenuItemResponse> model = CollectionModel.of(items);
        model.add(linkTo(methodOn(MenuItemController.class).list()).withSelfRel());
        return model;
    }

    private void addMenuItemLinks(MenuItemResponse item) {
        item.removeLinks();
        item.add(linkTo(methodOn(MenuItemController.class).getById(item.getId())).withSelfRel());
        item.add(linkTo(methodOn(MenuItemController.class).list()).withRel("collection"));
    }
}