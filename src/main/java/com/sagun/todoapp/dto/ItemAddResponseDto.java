package com.sagun.todoapp.dto;

import java.time.Instant;

public record ItemAddResponseDto(Long itemId, String title, String description, String message, boolean completed,Instant createdAt) {
}
