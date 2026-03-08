package com.repwise.userservice.dto;

public record UserResponse(
        Long id,
        String name,
        String email,
        String username
)
{}
