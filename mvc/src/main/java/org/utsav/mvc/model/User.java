package org.utsav.mvc.model;

import java.time.LocalDateTime;

public record User (Long id, String fullName, String email, String password, LocalDateTime createdAt) {}
