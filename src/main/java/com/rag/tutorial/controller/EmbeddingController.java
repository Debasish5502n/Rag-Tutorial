package com.rag.tutorial.controller;

import com.rag.tutorial.service.EmbeddingService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/embedding")
public class EmbeddingController {

    private final EmbeddingService embeddingService;

    public EmbeddingController(EmbeddingService embeddingService) {
        this.embeddingService = embeddingService;
    }

    @PostMapping("/test")
    public Map<String, Object> test(
            @RequestBody Map<String, String> request) {

        String text = request.get("text");

        var embedding = embeddingService.generateEmbedding(text);

        return Map.of(
                "dimensions", embedding.size(),
                "embedding", embedding
        );
    }
}