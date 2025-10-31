package org.example;

import java.io.Serializable;
import java.time.Instant;
import java.util.List;

public record OrderCreatedEvent(
        String orderId,
        Instant createdAt,
        List<OrderItemDto> items,
        long totalAmount,
        String customerNote
) implements Serializable {}
