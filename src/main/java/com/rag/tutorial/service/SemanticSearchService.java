package com.rag.tutorial.service;

import com.rag.tutorial.dto.SearchResult;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SemanticSearchService {

    private final JdbcTemplate jdbcTemplate;
    private final EmbeddingService embeddingService;

    public SemanticSearchService(
            JdbcTemplate jdbcTemplate,
            EmbeddingService embeddingService) {
        this.jdbcTemplate = jdbcTemplate;
        this.embeddingService = embeddingService;
    }

    public List<SearchResult> search(String question) {

        List<Double> embedding =
                embeddingService.generateEmbedding(question);

        String vector = embedding.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(",", "[", "]"));

        String sql = """
            SELECT id, file_name, content, similarity
            FROM match_document_chunks(
                CAST(? AS vector(1536)),
                5
            )
            """;

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new SearchResult(
                        rs.getLong("id"),
                        rs.getString("file_name"),
                        rs.getString("content"),
                        rs.getDouble("similarity")
                ),
                vector
        );
    }
}
