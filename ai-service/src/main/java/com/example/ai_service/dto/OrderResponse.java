package com.example.ai_service.dto;

public record OrderResponse(
        Long id,
        String orderDescription,
        String customerId,
        CustomerResponse customer
) {}
