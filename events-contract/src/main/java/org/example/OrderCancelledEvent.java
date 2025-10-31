package org.example;

import java.io.Serializable;
import java.time.Instant;

public record OrderCancelledEvent(
        String orderId,
        Instant cancelledAt,
        String reason
) implements Serializable {}
