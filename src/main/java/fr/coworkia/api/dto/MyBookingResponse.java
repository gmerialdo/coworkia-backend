package fr.coworkia.api.dto;

import fr.coworkia.api.entity.Slot;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record MyBookingResponse(
    Long id,
    String siteName,
    String zoneName,
    String workspaceCode,
    LocalDate startDate,
    Slot slot,
    LocalDateTime createdAt
) {}
