package com.example.serviceuser.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/users")
public class UserController {
    private final Map<Long, Map<String,String>> store = new ConcurrentHashMap<>();
    private final AtomicLong idGen = new AtomicLong(1);
    private final KafkaTemplate<String, Object> kafka;

    public UserController(KafkaTemplate<String, Object> kafka) {
        this.kafka = kafka;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Map<String,String> body) {
        long id = idGen.getAndIncrement();
        store.put(id, body);
        // send mail event
        kafka.send("mail-events", Map.of("to", body.get("email"), "subject", "Welcome", "body", "Welcome user"));
        return ResponseEntity.ok(Map.of("id", id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        store.remove(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        Object v = store.get(id);
        if (v==null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(v);
    }
}
