package com.example.mailservice.listener;

import com.example.mailservice.model.MailEvent;
import com.example.mailservice.service.MailSenderService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class MailEventListener {

    private final MailSenderService sender;

    public MailEventListener(MailSenderService sender) {
        this.sender = sender;
    }

    @KafkaListener(topics = "mail-events", groupId = "mail-service")
    public void onMessage(MailEvent event) {
        System.out.println("Received mail event: " + event.getTo());
        try {
            sender.send(event);
        } catch (Exception ex) {
            // log and swallow for now
            System.err.println("Failed sending mail: " + ex.getMessage());
        }
    }
}
