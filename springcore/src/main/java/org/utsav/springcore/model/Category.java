package org.utsav.springcore.model;

import java.time.LocalDateTime;

public record Category( Long categoryId, String name, String description, LocalDateTime createdAt) {}
