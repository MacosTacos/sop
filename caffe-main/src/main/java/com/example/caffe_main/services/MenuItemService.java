package com.example.caffe_main.services;

import com.example.caffe_main.model.MenuItem;
import com.example.contracts.dtos.requests.CreateMenuItemRequest;
import com.example.contracts.dtos.responses.MenuItemResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class MenuItemService {

    private final List<MenuItem> store = new ArrayList<>();
    private final AtomicLong seq = new AtomicLong(0);

    public MenuItemService() {
        add(new MenuItem(null, "Americano", 2000, true));
        add(new MenuItem(null, "Cappuccino", 3000, true));
        add(new MenuItem(null, "Latte", 3200, true));
    }

    public List<MenuItemResponse> list() {
        return store.stream().map(this::toResponse).collect(Collectors.toList());
    }

    public MenuItemResponse getById(String id) {
        return store.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst()
                .map(this::toResponse)
                .orElse(null);
    }

    public MenuItemResponse create(CreateMenuItemRequest req) {
        MenuItem m = new MenuItem(nextId(), req.name(), req.price(), req.available());
        store.add(m);
        return toResponse(m);
    }

    public MenuItem findModelByIdOrNull(String id) {
        return store.stream().filter(m -> m.getId().equals(id)).findFirst().orElse(null);
    }

    public boolean add(MenuItem m) {
        m.setId(nextId());
        store.add(m);
        return true;
    }

    private String nextId() {
        return "m" + seq.incrementAndGet();
    }

    private MenuItemResponse toResponse(MenuItem m) {
        MenuItemResponse r = new MenuItemResponse(m.getId(), m.getName(), m.getPrice(), m.isAvailable());
        return r;
    }
}
