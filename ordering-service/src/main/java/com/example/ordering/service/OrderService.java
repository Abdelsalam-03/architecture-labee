package com.example.ordering.service;

import com.example.ordering.client.MenuClient;
import com.example.ordering.dto.MenuItemDTO;
import com.example.ordering.dto.OrderRequest;
import com.example.ordering.model.Order;
import com.example.ordering.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderService {
    private final MenuClient menu;
    private final OrderRepository orders;

    public OrderService(MenuClient menu, OrderRepository orders) {
        this.menu = menu;
        this.orders = orders;
    }

    public Order placeOrder(OrderRequest request) {
        MenuItemDTO item = menu.getItem(request.item().strip());
        // Capture the quoted price so later menu changes cannot affect this order.
        Order order = new Order(UUID.randomUUID(), request.customer().strip(), item.name(), item.price());
        return orders.save(order);
    }
}
