package dev.LzGuimaraes.Security.config;

import lombok.Builder;

@Builder
public record JWTUserData(
    Long userId,
    String email
) {}
