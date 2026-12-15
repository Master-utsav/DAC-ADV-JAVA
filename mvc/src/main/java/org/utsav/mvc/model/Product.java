package org.utsav.mvc.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Product(Long id, String name, String description, BigDecimal price, int stock, LocalDateTime createdAt){}
