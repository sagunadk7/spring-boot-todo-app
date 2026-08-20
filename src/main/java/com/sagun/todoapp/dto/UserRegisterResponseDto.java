package com.sagun.todoapp.dto;

import java.time.Instant;

public record UserRegisterResponseDto(String username, String email, Instant createdAt) {
}
