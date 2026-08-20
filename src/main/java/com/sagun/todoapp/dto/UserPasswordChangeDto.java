package com.sagun.todoapp.dto;

public record UserPasswordChangeDto(String username,String email,String currentPassword,String newPassword) {
}
