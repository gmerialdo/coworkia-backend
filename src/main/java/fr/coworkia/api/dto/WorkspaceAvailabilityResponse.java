package fr.coworkia.api.dto;

public record WorkspaceAvailabilityResponse(
    Long workspaceId,
    Long zoneId,
    String code,
    boolean available
) {}
