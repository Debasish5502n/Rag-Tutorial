
package com.rag.tutorial.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DocumentChunkService {

    private final JdbcTemplate jdbcTemplate;
    private final EmbeddingService embeddingService;

    public DocumentChunkService(
            JdbcTemplate jdbcTemplate,
            EmbeddingService embeddingService) {
        this.jdbcTemplate = jdbcTemplate;
        this.embeddingService = embeddingService;
    }

    public void saveChunks(String fileName, List<String> chunks) {

        String sql = """
            INSERT INTO document_chunks
            (file_name, content, embedding)
            VALUES (?, ?, CAST(? AS vector))
            """;

        for (String chunk : chunks) {

            List<Double> embedding =
                    embeddingService.generateEmbedding(chunk);

            String vector = embedding.stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(",", "[", "]"));

            jdbcTemplate.update(
                    sql,
                    fileName,
                    chunk,
                    vector
            );
        }
    }
}

