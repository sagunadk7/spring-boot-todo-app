package com.sagun.todoapp.dto;

import com.sagun.todoapp.enums.TaskPriority;
import com.sagun.todoapp.enums.TaskStatus;

public record TaskResponse(Long TaskId, String title, TaskStatus status, String description, TaskPriority priority, boolean completed, String updatedAt) {
}
