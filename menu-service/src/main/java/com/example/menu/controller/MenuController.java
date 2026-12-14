package com.example.menu.controller;

import com.example.menu.dto.MenuItemResponse;
import com.example.menu.model.MenuItem;
import com.example.menu.service.MenuService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/menu")
public class MenuController {
    private final MenuService service;

    public MenuController(MenuService service) {
        this.service = service;
    }

    @GetMapping("/price")
    public MenuItemResponse getPrice(@RequestParam("item") String item) {
        MenuItem entry = service.getItem(item);
        return new MenuItemResponse(entry.name(), entry.price());
    }
}
