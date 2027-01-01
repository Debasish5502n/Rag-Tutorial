package com.rag.tutorial.controller;

import com.rag.tutorial.dto.SearchRequest;
import com.rag.tutorial.dto.SearchResult;
import com.rag.tutorial.service.SemanticSearchService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/search")
@CrossOrigin(origins = "http://localhost:5173")
public class SemanticSearchController {

    private final SemanticSearchService semanticSearchService;

    public SemanticSearchController(
            SemanticSearchService semanticSearchService) {
        this.semanticSearchService = semanticSearchService;
    }

    @PostMapping
    public Map<String, Object> search(
            @RequestBody SearchRequest request) {

        if (request.question() == null ||
                request.question().isBlank()) {
            throw new IllegalArgumentException(
                    "Question cannot be empty."
            );
        }

        List<SearchResult> results =
                semanticSearchService.search(request.question());

        return Map.of(
                "question", request.question(),
                "totalResults", results.size(),
                "results", results
        );
    }
}
