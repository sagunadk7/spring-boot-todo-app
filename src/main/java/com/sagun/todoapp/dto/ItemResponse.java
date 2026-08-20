package com.sagun.todoapp.dto;

import java.time.Instant;

public record ItemResponse(Long itemId,String title, String description, boolean completed,Instant createdAt) {
}
