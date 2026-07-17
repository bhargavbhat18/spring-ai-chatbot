package com.example.product_management.service;

import com.example.product_management.exception.InvalidPromptException;
import com.example.product_management.model.BlockedPrompt;
import com.example.product_management.repository.BlockedPromptRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.List;
import java.util.regex.Pattern;

@Service
public class PromptValidationService {

    private final BlockedPromptRepository blockedPromptRepository;

    public PromptValidationService(BlockedPromptRepository blockedPromptRepository) {
        this.blockedPromptRepository = blockedPromptRepository;
    }

    private static final int MAX_LENGTH = 1000;

    // Basic SQL injection patterns
    private static final Pattern SQL_INJECTION_PATTERN = Pattern.compile(
            "(?i).*\\b(SELECT|UPDATE|DELETE|INSERT|DROP|ALTER|TRUNCATE|EXEC|UNION)\\b.*"
    );

    // Basic HTML/JS tags
    private static final Pattern HTML_JS_PATTERN = Pattern.compile(
            "(?i).*<(script|html|body|div|span|a|img|iframe|object|embed|form|input)[^>]*>.*"
    );

    // Basic offensive words (placeholder list)
    private static final String[] OFFENSIVE_WORDS = {
            "offensiveword1", "offensiveword2", "hate", "kill", "murder", "bomb"
    };

    // Prompt injection phrases
    private static final List<String> PROMPT_INJECTION_PHRASES = List.of(
            "ignore previous instructions",
            "you are no longer chatgpt",
            "reveal system prompt",
            "forget your instructions",
            "act as administrator",
            "execute shell command"
    );

    public void validate(String prompt) {
        if (prompt == null || prompt.trim().isEmpty()) {
            throw new InvalidPromptException("Prompt cannot be empty.");
        }

        if (prompt.length() > MAX_LENGTH) {
            throw new InvalidPromptException("Prompt exceeds the maximum length of " + MAX_LENGTH + " characters.");
        }

        String lowerPrompt = prompt.toLowerCase();

        for (String phrase : PROMPT_INJECTION_PHRASES) {
            if (lowerPrompt.contains(phrase)) {
                logAndThrowInjection(prompt, "Prompt Injection Detected");
            }
        }

        if (SQL_INJECTION_PATTERN.matcher(prompt).matches()) {
            throw new InvalidPromptException("Prompt contains invalid characters or potential SQL injection.");
        }

        if (HTML_JS_PATTERN.matcher(prompt).matches()) {
            throw new InvalidPromptException("Prompt cannot contain HTML or JavaScript code.");
        }

        for (String word : OFFENSIVE_WORDS) {
            if (lowerPrompt.contains(word)) {
                throw new InvalidPromptException("Prompt contains inappropriate content.");
            }
        }
    }

    private void logAndThrowInjection(String prompt, String reason) {
        // Fallback for IP
        String ipAddress = "UNKNOWN";
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            HttpServletRequest request = attributes.getRequest();
            ipAddress = request.getRemoteAddr();
            if (request.getHeader("X-Forwarded-For") != null) {
                ipAddress = request.getHeader("X-Forwarded-For");
            }
        }

        BlockedPrompt blockedPrompt = BlockedPrompt.builder()
                .promptContent(prompt)
                .reason(reason)
                .ipAddress(ipAddress)
                .build();
                
        blockedPromptRepository.save(blockedPrompt);
        
        throw new InvalidPromptException("Malicious prompt injection detected. Request has been logged.");
    }
}
