package com.example.product_management.Controller;

import com.example.product_management.dto.ChatRequestDto;
import com.example.product_management.dto.ChatResponseDto;
import com.example.product_management.service.ChatServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "http://localhost:5173")
public class ChatController {

    private final ChatServiceImpl chatService;

    public ChatController(ChatServiceImpl chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ResponseEntity<ChatResponseDto> chatPost(@RequestBody ChatRequestDto request) {
        String answer = chatService.askAi(request.getMessage());
        ChatResponseDto response = new ChatResponseDto(request.getMessage(), answer);
        return ResponseEntity.ok(response);
    }
}