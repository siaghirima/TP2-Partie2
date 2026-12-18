package com.example.esb_service.processors;

import com.example.esb_service.dto.OrderDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.springframework.stereotype.Component;

@Component
public class OrderProcessor implements Processor {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void process(Exchange exchange) throws Exception {
        String method = exchange.getMessage().getHeader(Exchange.HTTP_METHOD, String.class);
        if (!"POST".equalsIgnoreCase(method) && !"PUT".equalsIgnoreCase(method)) {
            return;
        }

        String body = exchange.getMessage().getBody(String.class);
        if (body == null || body.isBlank()) {
            throw new IllegalArgumentException("Order payload is required");
        }

        OrderDto order = objectMapper.readValue(body, OrderDto.class);
        if (order.getClientId() == null) {
            throw new IllegalArgumentException("Order clientId is required");
        }
        if (order.getProductIds() == null || order.getProductIds().isEmpty()) {
            throw new IllegalArgumentException("Order productIds must not be empty");
        }
    }
}