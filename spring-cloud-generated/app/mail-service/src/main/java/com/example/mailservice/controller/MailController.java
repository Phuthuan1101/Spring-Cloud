package com.example.mailservice.controller;

import com.example.mailservice.model.MailEvent;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mail")
public class MailController {

    private final JavaMailSender mailSender;

    public MailController(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @PostMapping("/send-now")
    public ResponseEntity<?> sendNow(@RequestBody MailEvent ev) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setFrom("thuan110199@gmail.com");
        msg.setTo(ev.getTo());
        msg.setSubject(ev.getSubject());
        msg.setText(ev.getBody());
        mailSender.send(msg);
        return ResponseEntity.ok("sent");
    }
}
