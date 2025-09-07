package com.example.mailservice.controller;

import com.example.mailservice.model.MailEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mail")
public class MailController {

    private final KafkaTemplate<String, MailEvent> kafka;

    public MailController(KafkaTemplate<String, MailEvent> kafka) {
        this.kafka = kafka;
    }

    @PostMapping("/send")
    public String send(@RequestBody MailEvent event) {
        kafka.send("mail-events", event);
        return "queued";
    }
}
