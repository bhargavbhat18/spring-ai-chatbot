package com.example.product_management.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class ChatServiceImpl {

    private final RestTemplate restTemplate;
    private final PromptValidationService promptValidationService;

    @Value("${spring.ai.ollama.base-url:http://localhost:11434}")
    private String ollamaBaseUrl;

    @Value("${spring.ai.ollama.chat.options.model:qwen3.5:0.8b}")
    private String model;

    @Value("${spring.ai.ollama.chat.options.temperature:0.7}")
    private double temperature;

    public ChatServiceImpl(RestTemplate restTemplate, PromptValidationService promptValidationService) {
        this.restTemplate = restTemplate;
        this.promptValidationService = promptValidationService;
    }

    public String askAi(String message) {
        promptValidationService.validate(message);

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            String context = "User question: " + message + "\nPlease answer the user's question concisely.";

            Map<String, Object> body = Map.of(
                    "model", model,
                    "prompt", context,
                    "stream", false,
                    "options", Map.of("temperature", temperature)
            );

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

            ParameterizedTypeReference<Map<String, Object>> responseType =
                    new ParameterizedTypeReference<>() {};

            var responseEntity = restTemplate.exchange(
                    ollamaBaseUrl + "/api/generate",
                    HttpMethod.POST,
                    request,
                    responseType
            );

            Map<String, Object> responseBody = responseEntity.getBody();

            if (responseBody == null || responseBody.get("response") == null) {
                return "The local model returned an empty response.";
            }

            return responseBody.get("response").toString().trim();
        } catch (RestClientException ex) {
            return "I couldn't reach the local Ollama model. Error: " + ex.getMessage();
        }
    }
}