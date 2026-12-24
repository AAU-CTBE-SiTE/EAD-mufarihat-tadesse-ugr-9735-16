package com.example.ai_service.dto;

public record CustomerAssistantRequest(
        String customerId,
        String question
) {}