package com.example.menu.repository;

import com.example.menu.model.MenuItem;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;

@Repository
public class MenuRepository {
    private final Map<String, MenuItem> items = Map.of(
            "pizza", new MenuItem("pizza", new BigDecimal("120.00")),
            "burger", new MenuItem("burger", new BigDecimal("90.00"))
    );

    public Optional<MenuItem> findByName(String name) {
        return Optional.ofNullable(items.get(name));
    }
}
