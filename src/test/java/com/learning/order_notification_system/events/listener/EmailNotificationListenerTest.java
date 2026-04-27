package com.learning.order_notification_system.events.listener;

import com.learning.order_notification_system.events.event.OrderPlacedEvent;
import com.learning.order_notification_system.events.model.Order;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class EmailNotificationListenerTest {

    @InjectMocks
    private EmailNotificationListener listener;

    @Test
    @DisplayName("Test Email Notification Listener")
    void shouldSendEmailWhenOrderPlaced() {
        // Given
        Order order = new Order("1","test@example.com","4046780770");
        OrderPlacedEvent event = new OrderPlacedEvent(this, order);

        // When
        listener.handleOrderPlaced(event);

        // Then - no exception = success
    }


}
