package com.example.contracts.exceptions.order;

import com.example.contracts.dtos.Status;

public class InvalidOrderStateException extends OrderException {
    public InvalidOrderStateException(String orderId, Status from, Status to) {
        super("INVALID_ORDER_STATE",
                "Недопустимый переход статуса для заказа " + orderId + ": " + from + " -> " + to);
    }
}
