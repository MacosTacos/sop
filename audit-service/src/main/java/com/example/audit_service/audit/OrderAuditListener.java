package com.example.audit_service.audit;

import org.example.OrderCancelledEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.example.OrderCreatedEvent;
import org.example.OrderStatusChangedEvent;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderAuditListener {
    private static final Logger log = LoggerFactory.getLogger(OrderAuditListener.class);

    @Autowired
    private Jackson2JsonMessageConverter messageConverter;

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "orders-audit-queue-created", durable = "true"),
            exchange = @Exchange(name = "orders-exchange", type = "topic"),
            key = "order.created"
    ))
    public void onOrderCreated(OrderCreatedEvent event) {
        log.info("AUDIT: Order created: id={}, total={}, itemsCount={}",
                event.orderId(), event.totalAmount(), event.items() == null ? 0 : event.items().size());
    }

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "orders-audit-queue-status", durable = "true"),
            exchange = @Exchange(name = "orders-exchange", type = "topic"),
            key = "order.status.*"
    ))
    public void onOrderStatusChanged(Message message) {
        try {
            Object body = messageConverter.fromMessage(message);

            if (body instanceof OrderStatusChangedEvent ev) {
                log.info("AUDIT: Order status changed: id={}, from={}, to={}, at={}",
                        ev.orderId(), ev.oldStatus(), ev.newStatus(), ev.occurredAt());
            } else if (body instanceof OrderCancelledEvent c) {
                log.info("AUDIT: Order cancelled: id={}, at={}, reason={}",
                        c.orderId(), c.cancelledAt(), c.reason());
            } else {
                log.info("AUDIT: Unknown message type: {}", body != null ? body.getClass().getName() : "null");
            }
        } catch (Exception e) {
            log.error("AUDIT: Failed to process status change message", e);
        }
    }
}
