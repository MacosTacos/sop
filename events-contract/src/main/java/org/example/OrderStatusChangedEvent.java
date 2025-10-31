package org.example;

import java.io.Serializable;
import java.time.Instant;

public record OrderStatusChangedEvent(
        String orderId,
        String oldStatus,
        String newStatus,
        Instant occurredAt
) implements Serializable {}
