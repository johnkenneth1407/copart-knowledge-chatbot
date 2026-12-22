package com.example.demo.model;

import java.util.List;

public record EmbeddedChunk(
        String source,
        int chunkIndex,
        String content,
        List<Float> embedding
) {
}
