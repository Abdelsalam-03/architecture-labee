package com.example.ordering.client;

import com.example.ordering.dto.MenuItemDTO;

public interface MenuClient {
    MenuItemDTO getItem(String name);
}
