package com.learning.order_notification_system.events.service;

import com.learning.order_notification_system.events.event.OrderPlacedEvent;
import com.learning.order_notification_system.events.model.Order;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @Mock
    private ApplicationEventPublisher publisher;

    @InjectMocks
    private OrderService orderService;

    @Test
    @DisplayName("Test order placement event handling")
    void shouldPublishEventWhenOrderPlaced() {
        // Given
        String email = "test@example.com";
        String phone = "4048675309";

        // When
        Order order = orderService.placeOrder(email, phone);

        // Then
        assertThat(order.orderId()).isNotNull();
        assertThat(order.customerEmail()).isEqualTo(email);
        assertThat(order.customerPhone()).isEqualTo(phone);

        // Verify event publication
        ArgumentCaptor<OrderPlacedEvent> eventCaptor = ArgumentCaptor.forClass(OrderPlacedEvent.class);
        verify(publisher).publishEvent(eventCaptor.capture());

        OrderPlacedEvent event = eventCaptor.getValue();
        assertThat(event.getOrder().orderId()).isEqualTo(order.orderId());
        //assertThat(event.getOrder().customerEmail()).isEqualTo(email);
        //assertThat(event.getOrder().customerPhone()).isEqualTo(phone);

    }

}
