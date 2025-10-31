package com.example.contracts.dtos.responses;

import com.example.contracts.dtos.Status;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.hateoas.RepresentationModel;

import java.time.Instant;
import java.util.List;

@Schema(description = "Заказ")
public class OrderResponse extends RepresentationModel<OrderResponse> {
    private String id;
    private Instant createdAt;
    private Status status;
    private List<OrderItemResponse> items;
    private long totalAmount;
    private String customerNote;

    public OrderResponse() {
    }

    public OrderResponse(String id, Instant createdAt, Status status,
                         List<OrderItemResponse> items, long totalAmount, String customerNote) {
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

    public void setId(String id) {
        this.id = id;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public List<OrderItemResponse> getItems() {
        return items;
    }

    public void setItems(List<OrderItemResponse> items) {
        this.items = items;
    }

    public long getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(long totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getCustomerNote() {
        return customerNote;
    }

    public void setCustomerNote(String customerNote) {
        this.customerNote = customerNote;
    }
}
