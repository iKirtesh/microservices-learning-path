package com.example.notification.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {

    @KafkaListener(topics = "payment_completed", groupId = "notification-group")
    public void consumePaymentEvent(String message) {
        System.out.println("📩 Sending notification: " + message);
    }
}
