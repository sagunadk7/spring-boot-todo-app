package com.sagun.todoapp.dto;

import com.sagun.todoapp.enums.TaskPriority;

public record TaskAddRequestDto(String title, String description, TaskPriority priority) {
}
