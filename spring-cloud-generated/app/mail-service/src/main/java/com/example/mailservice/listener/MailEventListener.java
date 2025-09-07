package com.example.mailservice.listener;

import com.example.mailservice.model.MailEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class MailEventListener {

    private final JavaMailSender mailSender;

    public MailEventListener(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @KafkaListener(topics = "mail-events", groupId = "mail-service")
    public void onMessage(MailEvent event) {
        System.out.println("Received mail event for: " + event.getTo());
        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setFrom("thuan110199@gmail.com");
            msg.setTo(event.getTo());
            msg.setSubject(event.getSubject());
            msg.setText(event.getBody());
            mailSender.send(msg);
        } catch (Exception ex) {
            System.err.println("Failed to send mail: " + ex.getMessage());
        }
    }
}
