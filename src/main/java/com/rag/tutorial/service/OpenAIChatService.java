package com.rag.tutorial.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
public class OpenAIChatService {

    private final RestClient restClient;

    public OpenAIChatService(
            @Value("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") String apiKey) {

        this.restClient = RestClient.builder()
                .baseUrl("https://api.openai.com/v1")
                .defaultHeader(
                        "Authorization",
                        "Bearer " + apiKey
                )
                .build();
    }

    public String generateAnswer(
            String question,
            String context) {

        Map<String, Object> request = Map.of(
                "model", "gpt-4.1-mini",
                "messages", List.of(
                        Map.of(
                                "role", "system",
                                "content",
                                """
                                You are a helpful customer support assistant.

                                Answer the customer's question using ONLY
                                the provided knowledge base context.

                                If the answer is not available in the
                                context, say that you do not have enough
                                information and suggest contacting support.

                                Do not invent refund policies, phone numbers,
                                delivery guarantees or company policies.
                                """
                        ),
                        Map.of(
                                "role", "user",
                                "content",
                                "Knowledge Base Context:\n"
                                        + context
                                        + "\n\nCustomer Question:\n"
                                        + question
                        )
                )
        );

        Map response = restClient.post()
                .uri("/chat/completions")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(Map.class);

        List choices = (List) response.get("choices");

        Map firstChoice = (Map) choices.get(0);
        Map message = (Map) firstChoice.get("message");

        return (String) message.get("content");
    }
}
