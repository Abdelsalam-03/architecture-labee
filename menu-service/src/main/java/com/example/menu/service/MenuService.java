package com.example.menu.service;

import com.example.menu.exception.ItemNotFoundException;
import com.example.menu.model.MenuItem;
import com.example.menu.repository.MenuRepository;
import org.springframework.stereotype.Service;

@Service
public class MenuService {
    private final MenuRepository repository;

    public MenuService(MenuRepository repository) {
        this.repository = repository;
    }

    public MenuItem getItem(String name) {
        return repository.findByName(name).orElseThrow(ItemNotFoundException::new);
    }
}
