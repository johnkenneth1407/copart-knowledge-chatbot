package com.example.demo.service;

import com.example.demo.model.EmbeddedChunk;
import com.example.demo.model.KnowledgeChunk;

import jakarta.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VectorStoreService {

    private static final Logger logger =
            LoggerFactory.getLogger(VectorStoreService.class);

    private final TextChunkingService textChunkingService;
    private final EmbeddingService embeddingService;

    private List<EmbeddedChunk> vectorStore = List.of();

    public VectorStoreService(
            TextChunkingService textChunkingService,
            EmbeddingService embeddingService
    ) {
        this.textChunkingService = textChunkingService;
        this.embeddingService = embeddingService;
    }

    @PostConstruct
    public void initializeVectorStore() {

        List<EmbeddedChunk> embeddedChunks =
                new ArrayList<>();

        List<KnowledgeChunk> chunks =
                textChunkingService.getChunks();

        logger.info(
                "Generating embeddings for {} chunks...",
                chunks.size()
        );

        for (KnowledgeChunk chunk : chunks) {

            List<Float> embedding =
                    embeddingService.generateEmbedding(
                            chunk.content(),
                            "RETRIEVAL_DOCUMENT"
                    );

            EmbeddedChunk embeddedChunk =
                    new EmbeddedChunk(
                            chunk.source(),
                            chunk.chunkIndex(),
                            chunk.content(),
                            embedding
                    );

            embeddedChunks.add(embeddedChunk);

            logger.info(
                    "Embedded chunk {} from {}",
                    chunk.chunkIndex(),
                    chunk.source()
            );
        }

        vectorStore = List.copyOf(embeddedChunks);

        logger.info(
                "Vector store initialized with {} embeddings.",
                vectorStore.size()
        );
    }

    public List<EmbeddedChunk> getVectorStore() {
        return vectorStore;
    }
}
