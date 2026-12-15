package org.utsav.springcore.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Product(Long productId, Long categoryId, String name, String description, BigDecimal price, int stock, LocalDateTime createdAt) {}
