package com.sagun.todoapp.dto;

import com.sagun.todoapp.enums.TaskPriority;
import com.sagun.todoapp.enums.TaskStatus;

public record TaskUpdateDto(Long TaskId, String title, TaskStatus status,boolean completed, TaskPriority priority, String description, String updatedAt) {
}
