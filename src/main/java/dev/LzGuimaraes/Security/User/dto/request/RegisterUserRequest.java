package dev.LzGuimaraes.Security.User.dto.request;

import jakarta.validation.constraints.NotEmpty;

public record RegisterUserRequest(
    @NotEmpty(message = "Name cannot be empty")
    String name,
    @NotEmpty(message = "Email cannot be empty")
    String email,
    @NotEmpty(message = "Senha cannot be empty")
    String password
) {}
