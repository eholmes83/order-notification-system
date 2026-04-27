package com.learning.order_notification_system.events.service;

import com.learning.order_notification_system.events.event.OrderPlacedEvent;
import com.learning.order_notification_system.events.model.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderService {

    private static final Logger logger = LoggerFactory.getLogger(OrderService.class);
    private final ApplicationEventPublisher publisher;

    public OrderService(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }

    public Order placeOrder(String email, String phone) {
        String orderId = UUID.randomUUID().toString();

        Order order = new Order(orderId, email, phone);

        logger.info("Order placed with ID: {}", orderId);
        publisher.publishEvent(new OrderPlacedEvent(this, order));
        return order;
    }
}
