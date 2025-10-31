package com.example.caffe_main.controllers;

import com.example.contracts.controllers.MenuItemController;
import com.example.contracts.controllers.OrderController;
import com.example.contracts.controllers.RootController;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;


@RestController
public class RootControllerImpl implements RootController {

    @Override
    public RepresentationModel<?> root() {
        RepresentationModel<?> model = new RepresentationModel<>();
        model.add(
                linkTo(methodOn(MenuItemController.class).list()).withRel("menu-items"),
                linkTo(methodOn(OrderController.class).list(null, 0, 20)).withRel("orders"),
                linkTo(methodOn(RootController.class).root()).withSelfRel()
        );
        return model;
    }
}
