package com.acidpay.payment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class PaymentTest {

    @Test
    void processShouldReturnProcessingMessage() {

        // Arrange
        Payment payment = new Payment();

        // Act
        String result = payment.process();

        // Assert
        assertEquals("Processing payments", result);
    }
}