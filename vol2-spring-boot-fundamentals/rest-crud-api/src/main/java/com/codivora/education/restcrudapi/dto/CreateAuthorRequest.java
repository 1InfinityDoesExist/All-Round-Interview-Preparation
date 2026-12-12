package com.codivora.education.restcrudapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateAuthorRequest(
    @NotBlank(message = "Name is required")
        @Size(min = 1, max = 120, message = "Name must be between 1 and 120 characters")
        String name,
    @NotBlank(message = "Email is required") @Email(message = "Email must be valid")
        String email) {}
