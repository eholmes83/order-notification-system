package com.learning.order_notification_system;

import com.learning.order_notification_system.events.service.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class OrderNotificationSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderNotificationSystemApplication.class, args);
	}

	@Bean
    CommandLineRunner demo(OrderService orderService) {
		return args -> {
			System.out.println("\n=== Testing Order Notification System ===");

			orderService.placeOrder("test@aol.com", "4046780770");

			System.out.println("\n---\n");

			orderService.placeOrder("test2@aol.com", "4046780771");
			System.out.println("\n=== Testing Order Notification System Complete ===");
		};
	}

}
