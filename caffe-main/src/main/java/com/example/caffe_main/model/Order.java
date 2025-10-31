package com.example.caffe_main.model;

import com.example.contracts.dtos.Status;

import java.time.Instant;
import java.util.List;

public class Order {
    private String id;
    private Instant createdAt;
    private Status status;
    private List<OrderItem> items;
    private long totalAmount;
    private String customerNote;

    protected Order() {}

    public Order(String id, Instant createdAt, Status status, List<OrderItem> items, long totalAmount, String customerNote) {
        this.id = id;
        this.createdAt = createdAt;
        this.status = status;
        this.items = items;
        this.totalAmount = totalAmount;
        this.customerNote = customerNote;
    }

    public String getId() {
        return id;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Status getStatus() {
        return status;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public long getTotalAmount() {
        return totalAmount;
    }

    public String getCustomerNote() {
        return customerNote;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public void setTotalAmount(long totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void setCustomerNote(String customerNote) {
        this.customerNote = customerNote;
    }
}
