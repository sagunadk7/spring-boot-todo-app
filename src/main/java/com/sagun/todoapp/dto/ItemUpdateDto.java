package com.sagun.todoapp.dto;

public record ItemUpdateDto(Long itemId, String title, boolean completed,String description) {
}
