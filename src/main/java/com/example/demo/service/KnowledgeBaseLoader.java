package com.example.demo.service;

import com.example.demo.model.KnowledgeDocument;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class KnowledgeBaseLoader {

    private static final Logger logger =
            LoggerFactory.getLogger(KnowledgeBaseLoader.class);

    private List<KnowledgeDocument> documents = List.of();

    @PostConstruct
    public void loadDocuments() {

        try {
            PathMatchingResourcePatternResolver resolver =
                    new PathMatchingResourcePatternResolver();

            Resource[] resources = resolver.getResources(
                    "classpath*:knowledge-base/*.txt"
            );

            Arrays.sort(resources,
                    (a, b) -> a.getFilename()
                            .compareToIgnoreCase(b.getFilename()));

            List<KnowledgeDocument> loadedDocuments =
                    new ArrayList<>();

            for (Resource resource : resources) {

                String filename = resource.getFilename();

                // Keep validation questions separate from policy data.
                if ("RAG_Validation_Questions.txt"
                        .equalsIgnoreCase(filename)) {

                    logger.info(
                            "Skipping validation document: {}",
                            filename
                    );

                    continue;
                }

                String content;

                try (var inputStream = resource.getInputStream()) {
                    content = new String(
                            inputStream.readAllBytes(),
                            StandardCharsets.UTF_8
                    );
                }

                KnowledgeDocument document =
                        new KnowledgeDocument(filename, content);

                loadedDocuments.add(document);

                logger.info(
                        "Loaded knowledge document: {}",
                        filename
                );
            }

            if (loadedDocuments.isEmpty()) {
                throw new IllegalStateException(
                        "No knowledge-base documents found!"
                );
            }

            documents = List.copyOf(loadedDocuments);

            logger.info(
                    "Successfully loaded {} knowledge-base documents.",
                    documents.size()
            );

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Failed to load knowledge-base documents.", e
            );
        }
    }

    public List<KnowledgeDocument> getDocuments() {
        return documents;
    }
}
