package fr.coworkia.api.dto;

import fr.coworkia.api.entity.Slot;
import java.time.LocalDate;

public record ManagerBookingResponse(
    Long id,
    String username,
    String firstName,
    String lastName,
    String zoneName,
    String workspaceCode,
    LocalDate startDate,
    Slot slot
) {}
