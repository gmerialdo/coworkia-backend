package fr.coworkia.api.dto;

import java.time.LocalDate;
import java.util.List;

public record OccupancyHistoryResponse(
    Long siteId,
    LocalDate startDate,
    LocalDate endDate,
    List<OccupancyResponse> history
) {}
