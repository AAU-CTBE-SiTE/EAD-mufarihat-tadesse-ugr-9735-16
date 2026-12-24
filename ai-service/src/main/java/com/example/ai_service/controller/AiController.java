package com.example.ai_service.controller;

import com.example.ai_service.dto.CustomerAssistantRequest;
import com.example.ai_service.service.AiChatService;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AiChatService aiChatService;

    public AiController(AiChatService aiChatService) {
        this.aiChatService = aiChatService;
    }

    // General AI chat
    @GetMapping("/chat")
    public Map<String, String> chat(
            @RequestParam String message) {

        return Map.of(
                "response",
                aiChatService.chat(message)
        );
    }

    // AI-powered customer assistant
    @PostMapping("/customer-assistant")
    public Map<String, String> customerAssistant(
            @RequestBody CustomerAssistantRequest request) {

        String response = aiChatService.customerAssistant(
                request.customerId(),
                request.question()
        );

        return Map.of(
                "customerId", request.customerId(),
                "question", request.question(),
                "response", response
        );
    }
}
