package fr.coworkia.api.dto;

public record WorkspaceAvailabilityResponse(
    Long workspaceId,
    String code,
    boolean available
) {
}