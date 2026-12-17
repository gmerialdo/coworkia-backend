package fr.coworkia.api.controller;

import fr.coworkia.api.dto.OccupancyResponse;
import fr.coworkia.api.dto.OccupancyHistoryResponse;
import fr.coworkia.api.service.BookingService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/sites/{siteId}/occupancy")
public class OccupancyController {

    private final BookingService bookingService;

    public OccupancyController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // occupation journalière
    @GetMapping
    public OccupancyResponse getDailyOccupancy(
        @PathVariable Long siteId,
        @RequestParam
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        LocalDate date,
        Authentication authentication
    ) {
        return bookingService.getDailyOccupancy(
            authentication.getName(),
            siteId,
            date
        );
    }

    // historique de l'occupation
    @GetMapping("/history")
    public OccupancyHistoryResponse getOccupancyHistory(
        @PathVariable Long siteId,
        @RequestParam
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        LocalDate startDate,
        @RequestParam
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        LocalDate endDate,
        Authentication authentication
    ) {
        return bookingService.getOccupancyHistory(
            authentication.getName(),
            siteId,
            startDate,
            endDate
        );
    }
}
