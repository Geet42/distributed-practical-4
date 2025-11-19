package com.example.orderservice.controller;

import com.example.orderservice.dto.OrderResponseDto;
import com.example.orderservice.service.OrderProcessingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderProcessingService service;

    public OrderController(OrderProcessingService service) {
        this.service = service;
    }

    @PostMapping("/{userId}")
    public OrderResponseDto createOrder(@PathVariable Long userId) {
        return service.createOrder(userId);
    }
}
