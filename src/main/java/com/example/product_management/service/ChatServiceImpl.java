package com.example.product_management.service;

import com.example.product_management.model.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class ChatServiceImpl {

    private final RestTemplate restTemplate;
    private final UserService userService;
    private final PromptValidationService promptValidationService;

    @Value("${spring.ai.ollama.base-url:http://localhost:11434}")
    private String ollamaBaseUrl;

    @Value("${spring.ai.ollama.chat.options.model:qwen3.5:0.8b}")
    private String model;

    @Value("${spring.ai.ollama.chat.options.temperature:0.7}")
    private double temperature;

    public ChatServiceImpl(RestTemplate restTemplate, UserService userService, PromptValidationService promptValidationService) {
        this.restTemplate = restTemplate;
        this.userService = userService;
        this.promptValidationService = promptValidationService;
    }

    public String askAi(String message) {
        promptValidationService.validate(message);


        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            List<User> users = userService.getAllUsers();
            StringBuilder context = new StringBuilder("Here is the current list of users in the database:\n");
            for (User u : users) {
                context.append(String.format("- ID: %d, Name: %s, Email: %s, Age: %d\n", u.getId(), u.getName(), u.getEmail(), u.getAge()));
            }
            context.append("\nUser question: ").append(message).append("\nPlease answer the user's question concisely based on the user list provided above.");

            Map<String, Object> body = Map.of(
                    "model", model,
                    "prompt", context.toString(),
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