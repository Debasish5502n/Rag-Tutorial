package com.rag.tutorial.controller;

import com.rag.tutorial.dto.ChatRequest;
import com.rag.tutorial.dto.ChatResponse;
import com.rag.tutorial.service.RagService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = {
        "http://localhost:5173",
        "http://127.0.0.1:5500",
        "http://localhost:8080"
})
public class ChatController {

    private final RagService ragService;

    public ChatController(RagService ragService) {
        this.ragService = ragService;
    }

    @PostMapping
    public ChatResponse chat(
            @RequestBody ChatRequest request) {

        if (request.question() == null ||
                request.question().isBlank()) {
            throw new IllegalArgumentException(
                    "Question cannot be empty."
            );
        }

        String answer =
                ragService.askQuestion(request.question());

        return new ChatResponse(
                request.question(),
                answer
        );
    }
}
