package com.example.demo.controller;

import com.example.demo.model.EmbeddedChunk;
import com.example.demo.service.RetrievalService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/test")
public class RetrievalTestController {

    private final RetrievalService retrievalService;

    public RetrievalTestController(
            RetrievalService retrievalService) {
        this.retrievalService = retrievalService;
    }

    @GetMapping("/retrieval")
    public List<Map<String, Object>> testRetrieval(
            @RequestParam String question) {

        List<EmbeddedChunk> results =
                retrievalService.retrieveRelevantChunks(question);

        return results.stream()
                .map(chunk -> Map.<String, Object>of(
                        "source", chunk.source(),
                        "chunkIndex", chunk.chunkIndex(),
                        "content", chunk.content()
                ))
                .toList();
    }
}
