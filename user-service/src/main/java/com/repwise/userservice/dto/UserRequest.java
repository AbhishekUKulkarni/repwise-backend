package com.repwise.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequest(


        @NotBlank(message= "Name is required")
        String name,

        @Email(message= "Invalid Email Format")
        @NotBlank(message= "Email is required")
        String email,

        @Size(min=8,
                message= "Password must be at least 8 Characters")
        String password
) { }