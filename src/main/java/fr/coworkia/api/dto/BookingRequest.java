package fr.coworkia.api.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.FutureOrPresent;
import java.time.LocalDate;
import fr.coworkia.api.entity.Slot;

public record BookingRequest(

    @NotNull(message = "L'espace est obligatoire.")
    Long workspaceId,

    @NotNull(message = "La date est obligatoire.")
    @FutureOrPresent(message = "La date ne peut pas être dans le passé.")
    LocalDate startDate,

    @NotNull(message = "Le créneau est obligatoire.")
    Slot slot

) {}
