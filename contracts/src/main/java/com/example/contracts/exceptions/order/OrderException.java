package com.example.contracts.exceptions.order;

public abstract class OrderException extends RuntimeException {
    private final String code;

    protected OrderException(String code, String message) {
        super(message);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
