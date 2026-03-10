package com.repo.analyzer.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.repo.analyzer.dto.CodeReviewResponse; 
import lombok.RequiredArgsConstructor;
import com.fasterxml.jackson.databind.JsonNode;

@Service
@RequiredArgsConstructor
public class AiService {

    @Value("${OPENAI_API_KEY}")
    private String apiKey;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private static final String SYSTEM_PROMPT = """
            You are a senior backend engineer.

            Review this repository code and provide:

            1. Summary of the project
            2. List of potential issues
            3. Suggestions for improvement
            4. Code quality evaluation
            5. Based on the following code, generate 5 interview questions that an interviewer might ask the developer. 

            Return JSON with fields:
            summary, issues, suggestions, questions.

            Respond in Korean.

            Return ONLY valid JSON without markdown or explanation.
            """;;

    public CodeReviewResponse analyzeCode(String code) {
        WebClient client = WebClient.create("https://api.openai.com");

        Map<String,Object> body = Map.of(
            "model", "gpt-4o-mini",
            "messages", List.of(
                Map.of(
                    "role", "system",
                    "content", SYSTEM_PROMPT
                ),
                Map.of(
                    "role", "user",
                    "content", code
                )
            )
        );

        String response = client.post()
                .uri("/v1/chat/completions")
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .bodyValue(body)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        System.out.println("AI RAW RESPONSE");
        System.out.println(response);

        try {

            JsonNode root = objectMapper.readTree(response);

            String content = root
                    .get("choices")
                    .get(0)
                    .get("message")
                    .get("content")
                    .asText();

            content = content
                    .replace("```json", "")
                    .replace("```", "")
                    .trim();

            return objectMapper.readValue(content, CodeReviewResponse.class);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
