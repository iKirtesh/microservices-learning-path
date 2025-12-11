package com.example.order.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private static final String TOPIC = "order_created";

    @PostMapping
    public ResponseEntity<String> placeOrder(@RequestBody String orderData) {
        kafkaTemplate.send(TOPIC, orderData);
        return ResponseEntity.ok("✅ Order placed successfully: " + orderData);
    }
}
