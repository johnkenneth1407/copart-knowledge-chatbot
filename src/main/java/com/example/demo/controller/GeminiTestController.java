
package com.example.demo.controller;

import com.example.demo.service.GeminiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/test")
public class GeminiTestController {

    private final GeminiService geminiService;

    public GeminiTestController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @GetMapping("/gemini")
    public Map<String, String> testGemini() {

        String answer = geminiService.generateResponse(
                "Introduce yourself as the AI assistant for the Copart Knowledge Chatbot."
        );

        return Map.of(
                "status", "success",
                "model", "gemini-3.5-flash-lite",
                "response", answer
        );
    }
}
