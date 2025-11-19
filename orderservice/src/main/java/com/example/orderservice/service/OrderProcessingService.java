package com.example.orderservice.service;

import com.example.orderservice.dto.OrderResponseDto;
import com.example.orderservice.dto.UserDto;
import com.example.orderservice.exception.UserServiceException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class OrderProcessingService {

    private final WebClient webClient;

    public OrderProcessingService(@Value("${user-service.url}") String userServiceUrl) {
        this.webClient = WebClient.builder()
                .baseUrl(userServiceUrl)
                .build();
    }

    public OrderResponseDto createOrder(Long userId) {

        UserDto user;

        try {
            user = webClient.get()
                    .uri("/users/" + userId)
                    .retrieve()
                    .bodyToMono(UserDto.class)
                    .block();
        }
        catch (Exception ex) {
            throw new UserServiceException("Failed to fetch user from user-service");
        }

        String message = "Order confirmed for " + user.getName();
        return new OrderResponseDto(message, user.getId(), user.getLoyaltyTier());
    }
}
