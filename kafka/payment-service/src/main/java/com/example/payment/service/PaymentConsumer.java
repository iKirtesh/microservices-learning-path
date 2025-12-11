package com.example.payment.service;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentConsumer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    @KafkaListener(topics = "order_created", groupId = "payment-group")
    public void consumeOrder(String message) {
        System.out.println("💰 Processing payment for: " + message);
        kafkaTemplate.send("payment_completed", "Payment done for: " + message);
    }
}
