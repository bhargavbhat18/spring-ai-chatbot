package com.example.product_management.service;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public String askAi(String message) {

        if (message == null || message.isBlank()) {
            return "Please provide a valid message.";
        }

        return chatClient
                .prompt()
                .user(message)
                .call()
                .content();
    }
}