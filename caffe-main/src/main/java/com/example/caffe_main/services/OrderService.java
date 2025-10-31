package com.example.caffe_main.services;

import com.example.caffe_main.config.RabbitMQConfig;
import com.example.caffe_main.model.MenuItem;
import com.example.caffe_main.model.Order;
import com.example.caffe_main.model.OrderItem;
import com.example.contracts.dtos.Status;
import com.example.contracts.dtos.requests.ChangeStatusRequest;
import com.example.contracts.dtos.requests.CreateOrderRequest;
import com.example.contracts.dtos.responses.OrderItemResponse;
import com.example.contracts.dtos.responses.OrderResponse;
import com.example.contracts.exceptions.order.InvalidOrderStateException;
import com.example.contracts.exceptions.order.MenuItemNotFoundException;
import com.example.contracts.exceptions.order.MenuItemUnavailableException;
import com.example.contracts.exceptions.order.OrderNotFoundException;
import org.example.OrderCancelledEvent;
import org.example.OrderCreatedEvent;
import org.example.OrderItemDto;
import org.example.OrderStatusChangedEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final List<Order> store = new ArrayList<>();
    private final AtomicLong seq = new AtomicLong(0);

    private final MenuItemService menuItemService;
    private final RabbitTemplate rabbitTemplate;

    public OrderService(MenuItemService menuItemService, RabbitTemplate rabbitTemplate) {
        this.menuItemService = menuItemService;
        this.rabbitTemplate = rabbitTemplate;
    }

    public OrderResponse create(CreateOrderRequest req) {
        List<OrderItem> items = new ArrayList<>();
        for (CreateOrderRequest.Item it : req.items()) {
            MenuItem mi = menuItemService.findModelByIdOrNull(it.menuItemId());
            if (mi == null) {
                throw new MenuItemNotFoundException(it.menuItemId());
            }
            if (!mi.isAvailable()) {
                throw new MenuItemUnavailableException(it.menuItemId());
            }
            items.add(new OrderItem(mi.getId(), mi.getName(), mi.getPrice(), it.qty()));
        }

        long total = items.stream().mapToLong(OrderItem::lineTotal).sum();

        Order order = new Order(nextId(), Instant.now(), Status.CREATED, items, total, req.customerNote());

        List<OrderItemDto> dtoItems = order.getItems().stream()
                .map(i -> new OrderItemDto(i.getMenuItemId(), i.getName(), i.getUnitPrice(), i.getQty()))
                .toList();

        OrderCreatedEvent event = new OrderCreatedEvent(order.getId(), order.getCreatedAt(), dtoItems, order.getTotalAmount(), order.getCustomerNote());

        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, "order.created", event);

        store.add(order);
        return toResponse(order);
    }

    public OrderResponse getById(String id) {
        return store.stream().filter(o -> o.getId().equals(id)).findFirst()
                .map(this::toResponse)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }

    public List<OrderResponse> list(Status status, int offset, int limit) {
        return store.stream()
                .filter(o -> status == null || o.getStatus() == status)
                .skip(offset)
                .limit(limit)
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public OrderResponse changeStatus(String id, ChangeStatusRequest req) {
        Order order = store.stream().filter(o -> o.getId().equals(id)).findFirst()
                .orElseThrow(() -> new OrderNotFoundException(id));

        Status from = order.getStatus();
        Status to = req.newStatus();

        if (!isValidTransition(from, to)) {
            throw new InvalidOrderStateException(id, from, to);
        }

        OrderStatusChangedEvent ev = new OrderStatusChangedEvent(id, order.getStatus().name(), req.newStatus().name(), Instant.now());

        order.setStatus(to);

        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, "order.status." + order.getStatus().name().toLowerCase(), ev);

        return toResponse(order);
    }

    public OrderResponse cancel(String id) {
        Order order = store.stream().filter(o -> o.getId().equals(id)).findFirst()
                .orElseThrow(() -> new OrderNotFoundException(id));

        if (order.getStatus() == Status.COMPLETED || order.getStatus() == Status.CANCELED) {
            throw new InvalidOrderStateException(id, order.getStatus(), Status.CANCELED);
        }

        order.setStatus(Status.CANCELED);
        OrderCancelledEvent ev = new OrderCancelledEvent(id, Instant.now(), "cancelled by user");
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, "order.status.cancelled", ev);

        return toResponse(order);
    }

    private boolean isValidTransition(Status from, Status to) {
        /*if (from == to)*/ return true;
//        return switch (from) {
//            case CREATED -> to == Status.IN_PROGRESS || to == Status.CANCELED;
//            case IN_PROGRESS -> to == Status.READY || to == Status.CANCELED;
//            case READY -> to == Status.COMPLETED || to == Status.CANCELED;
//            case COMPLETED, CANCELED -> false;
//        };
    }

    private String nextId() {
        return "o" + seq.incrementAndGet();
    }

    private OrderResponse toResponse(Order o) {
        List<OrderItemResponse> items = o.getItems().stream()
                .map(i -> new OrderItemResponse(i.getMenuItemId(), i.getName(), i.getUnitPrice(), i.getQty(), i.lineTotal()))
                .collect(Collectors.toList());
        OrderResponse r = new OrderResponse();
        r.setId(o.getId());
        r.setCreatedAt(o.getCreatedAt());
        r.setStatus(o.getStatus());
        r.setItems(items);
        r.setTotalAmount(o.getTotalAmount());
        r.setCustomerNote(o.getCustomerNote());
        return r;
    }
}
