package com.example.contracts.exceptions.order;

public class OrderNotFoundException extends OrderException {
    public OrderNotFoundException(String orderId) {
        super("ORDER_NOT_FOUND", "Заказ не найден: " + orderId);
    }
}
