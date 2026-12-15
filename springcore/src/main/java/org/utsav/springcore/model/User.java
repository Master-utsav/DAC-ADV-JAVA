package org.utsav.springcore.model;

import java.time.LocalDateTime;

public record User(Long id, String fullName, String email, String password, LocalDateTime createdAt) {}
