package com.example.ordering.model;

import java.math.BigDecimal;
import java.util.UUID;

public record Order(UUID id, String customer, String item, BigDecimal price) {}
