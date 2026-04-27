package com.learning.order_notification_system.add;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddTest {

    @Test
    @DisplayName("Test addition of two numbers")
    void add() {
        Add add = new Add();
        int result = add.add(2, 3);
        assertEquals(5, result, "2 + 3 should equal 5");
    }
}
