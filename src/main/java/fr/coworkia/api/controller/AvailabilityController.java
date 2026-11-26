package fr.coworkia.api.controller;

import fr.coworkia.api.dto.WorkspaceAvailabilityResponse;
import fr.coworkia.api.entity.Slot;
import fr.coworkia.api.service.BookingService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/sites/{siteId}/availability")
public class AvailabilityController {

    private final BookingService bookingService;

    public AvailabilityController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public List<WorkspaceAvailabilityResponse> getAvailability(
        @PathVariable Long siteId,
        @RequestParam
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        LocalDate date,
        @RequestParam Slot slot
    ) {
        return bookingService.getAvailability(siteId, date, slot);
    }
}