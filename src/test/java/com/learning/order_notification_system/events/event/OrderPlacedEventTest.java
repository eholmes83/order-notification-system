package com.learning.order_notification_system.events.event;

import com.learning.order_notification_system.events.model.Order;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class OrderPlacedEventTest {

    @Test
    @DisplayName("Test Order Placed Event")
    void shouldCreateEventWithOrder() {
        // Given
        Order order = new Order("1","test@example.com","6787700404");

        // When
        OrderPlacedEvent event = new OrderPlacedEvent(this, order);

        // Then
        assertThat(event.getOrder()).isEqualTo(order);
        assertThat(event.getSource()).isEqualTo(this);
    }
}
