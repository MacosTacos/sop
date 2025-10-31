package org.example;

import java.io.Serializable;

public record OrderItemDto(
        String menuItemId,
        String name,
        long unitPrice,
        int qty
) implements Serializable {}
