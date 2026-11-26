package fr.coworkia.api.dto;

public record WorkspaceResponse(
    Long id,
    String code,
    Long zoneId
) {}
