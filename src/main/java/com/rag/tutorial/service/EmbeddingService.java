package com.rag.tutorial.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
public class EmbeddingService {

    private final RestClient restClient;

    public EmbeddingService(
            @Value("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") String apiKey) {

        this.restClient = RestClient.builder()
                .baseUrl("https://api.openai.com/v1")
                .defaultHeader(
                        "Authorization",
                        "Bearer " + apiKey
                )
                .build();
    }

    public List<Double> generateEmbedding(String text) {

        Map<String, Object> request = Map.of(
                "model", "text-embedding-3-small",
                "input", text
        );

        Map response = restClient.post()
                .uri("/embeddings")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(Map.class);

        List data = (List) response.get("data");

        Map firstResult = (Map) data.get(0);

        return (List<Double>) firstResult.get("embedding");
    }
}