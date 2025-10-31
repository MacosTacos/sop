package com.example.caffe_main.controllers;

import com.example.caffe_main.services.OrderService;
import com.example.contracts.controllers.OrderController;
import com.example.contracts.dtos.Status;
import com.example.contracts.dtos.requests.ChangeStatusRequest;
import com.example.contracts.dtos.requests.CreateOrderRequest;
import com.example.contracts.dtos.responses.OrderResponse;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.Link;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
public class OrderControllerImpl implements OrderController {

    private final OrderService orderService;

    public OrderControllerImpl(OrderService orderService) {
        this.orderService = orderService;
    }

    @Override
    public ResponseEntity<OrderResponse> create(CreateOrderRequest request) {
        OrderResponse created = orderService.create(request);
        addOrderLinks(created);
        Link self = created.getRequiredLink("self");
        return ResponseEntity.created(URI.create(self.getHref())).body(created);
    }

    @Override
    public OrderResponse getById(String id) {
        OrderResponse order = orderService.getById(id);
        addOrderLinks(order);
        return order;
    }

    @Override
    public CollectionModel<OrderResponse> list(Status status, int offset, int limit) {
        List<OrderResponse> orders = orderService.list(status, offset, limit);
        orders.forEach(this::addOrderLinks);
        CollectionModel<OrderResponse> model = CollectionModel.of(orders);
        model.add(linkTo(methodOn(OrderController.class).list(status, offset, limit)).withSelfRel());
        return model;
    }

    @Override
    public OrderResponse changeStatus(String id, ChangeStatusRequest request) {
        OrderResponse updated = orderService.changeStatus(id, request);
        addOrderLinks(updated);
        return updated;
    }

    @Override
    public OrderResponse cancel(String id) {
        OrderResponse updated = orderService.cancel(id);
        addOrderLinks(updated);
        return updated;
    }

    private void addOrderLinks(OrderResponse order) {
        order.removeLinks();
        order.add(linkTo(methodOn(OrderController.class).getById(order.getId())).withSelfRel());
        order.add(linkTo(methodOn(OrderController.class).list(null, 0, 20)).withRel("collection"));
        order.add(linkTo(methodOn(OrderController.class).changeStatus(order.getId(), null)).withRel("change-status"));
        order.add(linkTo(methodOn(OrderController.class).cancel(order.getId())).withRel("cancel"));
    }

}