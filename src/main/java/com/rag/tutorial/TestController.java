package com.rag.tutorial;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/")
    public String home() {
        return "RAG Chatbot Backend is Running!";
    }

    @GetMapping("/api/health")
    public String health() {
        return "Application is healthy!";
    }
}