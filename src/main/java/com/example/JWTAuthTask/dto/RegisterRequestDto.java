package com.example.JWTAuthTask.dto;

public record RegisterRequestDto(
        String username,
        String email,
        String password,
        String roles
) {
}
