package com.example.mailservice.listener;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class MailEventListener {

    @KafkaListener(topics = "mail-events", groupId = "mail-service")
    public void onMessage(String message) {
        // TODO: integrate with real SMTP provider
        System.out.println("Received mail event: " + message);
    }
}
