package fr.coworkia.api.controller;

import fr.coworkia.api.dto.BookingRequest;
import fr.coworkia.api.dto.BookingResponse;
import fr.coworkia.api.dto.ManagerBookingResponse;
import fr.coworkia.api.entity.Booking;
import fr.coworkia.api.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/sites/{siteId}/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookingResponse createBooking(
        @PathVariable Long siteId,
        @Valid @RequestBody BookingRequest request,
        Authentication authentication
    ) {
        Booking booking = bookingService.createBooking(
            authentication.getName(),
            siteId,
            request.workspaceId(),
            request.startDate(),
            request.slot()
        );
        return new BookingResponse(
            booking.getId(),
            booking.getWorkspace().getCode(),
            booking.getStartDate(),
            booking.getSlot()
        );
    }

    @GetMapping
    public List<ManagerBookingResponse> getManagerBookings(
        @PathVariable Long siteId,
        Authentication authentication
    ) {
        return bookingService.getManagerBookings(
            authentication.getName(),
            siteId
        );
    }
}
