package com.example.ordering.controller;

import com.example.ordering.dto.OrderRequest;
import com.example.ordering.dto.OrderResponse;
import com.example.ordering.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse placeOrder(@RequestBody OrderRequest request) {
        if (!StringUtils.hasText(request.customer()) || !StringUtils.hasText(request.item())) {
            throw new IllegalArgumentException("Both customer and item are required");
        }
        return OrderResponse.from(service.placeOrder(request));
    }
}
