package com.example.demo.service;

import com.example.demo.model.EmbeddedChunk;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class RetrievalService {

    private final EmbeddingService embeddingService;
    private final VectorStoreService vectorStoreService;

    private static final int TOP_K = 3;

    public RetrievalService(
            EmbeddingService embeddingService,
            VectorStoreService vectorStoreService
    ) {
        this.embeddingService = embeddingService;
        this.vectorStoreService = vectorStoreService;
    }

    public List<EmbeddedChunk> retrieveRelevantChunks(
            String question
    ) {

        // Convert user question into an embedding.
        List<Float> queryEmbedding =
                embeddingService.generateEmbedding(
                        question,
                        "RETRIEVAL_QUERY"
                );

        // Compare query with stored document embeddings.
        return vectorStoreService.getVectorStore()
                .stream()
                .sorted(
                        Comparator.comparingDouble(
                                (EmbeddedChunk chunk) ->
                                        cosineSimilarity(
                                                queryEmbedding,
                                                chunk.embedding()
                                        )
                        ).reversed()
                )
                .limit(TOP_K)
                .toList();
    }

    private double cosineSimilarity(
            List<Float> vectorA,
            List<Float> vectorB
    ) {

        if (vectorA.size() != vectorB.size()
                || vectorA.isEmpty()) {
            throw new IllegalArgumentException(
                    "Embedding dimensions do not match."
            );
        }

        double dotProduct = 0.0;
        double magnitudeA = 0.0;
        double magnitudeB = 0.0;

        for (int i = 0; i < vectorA.size(); i++) {

            double a = vectorA.get(i);
            double b = vectorB.get(i);

            dotProduct += a * b;
            magnitudeA += a * a;
            magnitudeB += b * b;
        }

        double denominator =
                Math.sqrt(magnitudeA) *
                Math.sqrt(magnitudeB);

        if (denominator == 0.0) {
            return 0.0;
        }

        return dotProduct / denominator;
    }
}
