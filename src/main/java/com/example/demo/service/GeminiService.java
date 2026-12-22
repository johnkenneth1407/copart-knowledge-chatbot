
package com.example.demo.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    private final Client client;

    private static final String MODEL_NAME = "gemini-3.5-flash-lite";

    public GeminiService() {
        this.client = new Client();
    }

    public String generateResponse(String prompt) {

        GenerateContentResponse response =
                client.models.generateContent(
                        MODEL_NAME,
                        prompt,
                        null
                );

        return response.text();
    }
}
