package com.rag.tutorial.dto;

public record SearchResult(
        Long id,
        String fileName,
        String content,
        Double similarity
) {
}

