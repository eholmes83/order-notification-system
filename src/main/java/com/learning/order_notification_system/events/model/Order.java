package com.learning.order_notification_system.events.model;

public record Order(String orderId, String customerEmail, String customerPhone) {
}
