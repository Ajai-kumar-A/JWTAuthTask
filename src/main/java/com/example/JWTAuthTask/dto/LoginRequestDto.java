package com.example.JWTAuthTask.dto;

public record LoginRequestDto(
        String email,
        String password
) {
}
