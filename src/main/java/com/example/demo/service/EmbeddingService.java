package com.example.demo.service;

import com.google.genai.Client;
import com.google.genai.types.EmbedContentConfig;
import com.google.genai.types.EmbedContentResponse;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmbeddingService {

    private final Client client;

    private static final String EMBEDDING_MODEL =
            "gemini-embedding-001";

    public EmbeddingService() {
        this.client = new Client();
    }

    public List<Float> generateEmbedding(
            String text,
            String taskType
    ) {

        EmbedContentConfig config =
                EmbedContentConfig.builder()
                        .taskType(taskType)
                        .outputDimensionality(768)
                        .build();

        EmbedContentResponse response =
                client.models.embedContent(
                        EMBEDDING_MODEL,
                        text,
                        config
                );

        return response.embeddings()
                .orElseThrow(() ->
                        new IllegalStateException(
                                "No embedding returned by Gemini"
                        ))
                .get(0)
                .values()
                .orElseThrow(() ->
                        new IllegalStateException(
                                "Embedding vector is empty"
                        ));
    }
}
