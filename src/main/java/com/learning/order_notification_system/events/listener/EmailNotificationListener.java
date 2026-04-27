package com.learning.order_notification_system.events.listener;

import com.learning.order_notification_system.events.event.OrderPlacedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationListener {

    private static final Logger logger = LoggerFactory.getLogger(EmailNotificationListener.class);

    @EventListener
    public void handleOrderPlaced(OrderPlacedEvent event) {
        String email = event.getOrder().customerEmail();
        String orderId = event.getOrder().orderId();

        logger.info("Sending email to {}", email);
        sendEmail(email, orderId);
    }

    void sendEmail(String email, String orderId) {
        // TODO: Implement email sending logic
        logger.info("Email sent to {}", email);
    }

}
