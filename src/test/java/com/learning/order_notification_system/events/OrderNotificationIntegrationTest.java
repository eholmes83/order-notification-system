package com.learning.order_notification_system.events;

import com.learning.order_notification_system.events.model.Order;
import com.learning.order_notification_system.events.service.OrderService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ExtendWith(OutputCaptureExtension.class)
public class OrderNotificationIntegrationTest {

    @Autowired
    private OrderService orderService;

    @Test
    @DisplayName("Test Order Email Notification Integration")
    void shouldTriggerEmailNotification(CapturedOutput output) {
        // Given
        Order order = orderService.placeOrder("test@aol.com", "4046780770");

        // Then
        String logs = output.getOut();
        assertThat(logs).contains("Sending email to test@aol.com");
        assertThat(logs).contains("Email sent to test@aol.com");
    }
}
