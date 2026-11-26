package fr.coworkia.api.dto;

import fr.coworkia.api.entity.Slot;
import java.time.LocalDate;

public record BookingResponse(
    Long id,
    String workspaceCode,
    LocalDate startDate,
    Slot slot
) {}
