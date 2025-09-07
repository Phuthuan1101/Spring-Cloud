package com.example.mailservice.service;

import com.example.mailservice.model.MailEvent;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailSenderService {
    private final JavaMailSender mailSender;

    public MailSenderService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void send(MailEvent event) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(event.getTo());
        msg.setSubject(event.getSubject());
        msg.setText(event.getBody());
        mailSender.send(msg);
    }
}
