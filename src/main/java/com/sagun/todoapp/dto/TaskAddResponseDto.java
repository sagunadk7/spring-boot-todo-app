package com.sagun.todoapp.dto;

import com.sagun.todoapp.enums.TaskPriority;

import java.time.Instant;

public record TaskAddResponseDto(Long TaskId, String title, TaskPriority priority, String description, String message, boolean completed, String createdAt) {
}
