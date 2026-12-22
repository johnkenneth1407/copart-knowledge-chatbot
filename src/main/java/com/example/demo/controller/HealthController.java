
package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/api/health")
    public Map<String, String> healthCheck() {

        return Map.of(
            "status", "UP",
            "application", "Copart Knowledge Chatbot",
            "version", "1.0.0",
            "message", "Knowledge Chatbot backend is running successfully!"
        );
    }
}
