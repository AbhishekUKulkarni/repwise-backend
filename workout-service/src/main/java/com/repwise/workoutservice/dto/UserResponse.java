package com.repwise.workoutservice.dto;

public record UserResponse(
        Long id,
        String name,
        String email,
        String username
)
{}
