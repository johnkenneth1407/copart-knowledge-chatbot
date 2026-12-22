package com.example.demo.model;

public record KnowledgeChunk(
        String source,
        int chunkIndex,
        String content
) {
}
