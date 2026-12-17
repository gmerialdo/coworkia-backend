package fr.coworkia.api.dto;

import java.time.LocalDate;

public record OccupancyResponse(
    LocalDate date,
    long totalWorkspaces,
    long morningBookings,
    double morningRate,
    long afternoonBookings,
    double afternoonRate,
    double dailyRate
) {}
