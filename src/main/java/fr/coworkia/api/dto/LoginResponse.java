package fr.coworkia.api.dto;

public record LoginResponse(
    String token,
    String tokenType,
    String role
) {}
