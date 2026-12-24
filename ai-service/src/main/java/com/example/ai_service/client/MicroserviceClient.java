package com.example.ai_service.client;

import com.example.ai_service.dto.CustomerResponse;
import com.example.ai_service.dto.OrderResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class MicroserviceClient {

    private final RestClient restClient;

    @Value("${customer.service.url}")
    private String customerServiceUrl;

    @Value("${order.service.url}")
    private String orderServiceUrl;

    public MicroserviceClient(RestClient.Builder builder) {
        this.restClient = builder.build();
    }

    public CustomerResponse getCustomer(String customerId) {
        return restClient.get()
                .uri(customerServiceUrl + "/customers/{id}", customerId)
                .retrieve()
                .body(CustomerResponse.class);
    }

    public OrderResponse getCustomerOrder(String customerId) {
        return restClient.get()
                .uri(orderServiceUrl + "/orders/customer/{customerId}", customerId)
                .retrieve()
                .body(OrderResponse.class);
    }
}