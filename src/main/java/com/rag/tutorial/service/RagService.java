package com.rag.tutorial.service;

import com.rag.tutorial.dto.SearchResult;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RagService {

    private final SemanticSearchService semanticSearchService;
    private final OpenAIChatService openAIChatService;

    public RagService(
            SemanticSearchService semanticSearchService,
            OpenAIChatService openAIChatService) {

        this.semanticSearchService = semanticSearchService;
        this.openAIChatService = openAIChatService;
    }

    public String askQuestion(String question) {

        // 1. Retrieve relevant PDF chunks
        List<SearchResult> results =
                semanticSearchService.search(question);

        if (results.isEmpty()) {
            return "I could not find relevant information "
                    + "in the knowledge base. Please contact support.";
        }

        // 2. Build context from retrieved chunks
        String context = results.stream()
                .map(SearchResult::content)
                .collect(Collectors.joining("\n\n"));

        // 3. Generate answer using OpenAI
        return openAIChatService.generateAnswer(
                question,
                context
        );
    }
}
