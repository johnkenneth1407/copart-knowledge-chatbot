package com.example.demo.service;

import com.example.demo.model.KnowledgeChunk;
import com.example.demo.model.KnowledgeDocument;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TextChunkingService {

    private static final Logger logger =
            LoggerFactory.getLogger(TextChunkingService.class);

    private static final int CHUNK_SIZE = 500;
    private static final int OVERLAP = 80;

    private final KnowledgeBaseLoader knowledgeBaseLoader;

    private List<KnowledgeChunk> chunks = List.of();

    public TextChunkingService(KnowledgeBaseLoader knowledgeBaseLoader) {
        this.knowledgeBaseLoader = knowledgeBaseLoader;
    }

    @PostConstruct
    public void createChunks() {

        List<KnowledgeChunk> allChunks = new ArrayList<>();

        for (KnowledgeDocument document :
                knowledgeBaseLoader.getDocuments()) {

            String content = document.content().trim();

            int start = 0;
            int chunkIndex = 0;

            while (start < content.length()) {

                int end = Math.min(
                        start + CHUNK_SIZE,
                        content.length()
                );

                // Prefer ending at a word boundary.
                if (end < content.length()) {
                    int boundary = content.lastIndexOf(
                            ' ', end
                    );

                    if (boundary > start + 350) {
                        end = boundary;
                    }
                }

                String chunkContent =
                        content.substring(start, end).trim();

                if (!chunkContent.isEmpty()) {

                    KnowledgeChunk chunk = new KnowledgeChunk(
                            document.source(),
                            chunkIndex,
                            chunkContent
                    );

                    allChunks.add(chunk);
                    chunkIndex++;
                }

                if (end >= content.length()) {
                    break;
                }

                start = Math.max(start + 1, end - OVERLAP);
            }

            logger.info(
                    "Created {} chunks from {}",
                    chunkIndex,
                    document.source()
            );
        }

        chunks = List.copyOf(allChunks);

        logger.info(
                "Total knowledge chunks created: {}",
                chunks.size()
        );
    }

    public List<KnowledgeChunk> getChunks() {
        return chunks;
    }
}
