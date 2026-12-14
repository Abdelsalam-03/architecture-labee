package com.example.ordering.dto;

import com.example.ordering.model.Order;

import java.math.BigDecimal;
import java.util.UUID;

public record OrderResponse(UUID id, String customer, String item, BigDecimal price, String message) {
    public static OrderResponse from(Order order) {
        String message = "Order for " + order.item() + " costs " + order.price().toPlainString() + " EGP";
        return new OrderResponse(order.id(), order.customer(), order.item(), order.price(), message);
    }
}
