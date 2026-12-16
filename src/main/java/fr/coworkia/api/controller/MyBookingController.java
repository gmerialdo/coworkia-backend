package fr.coworkia.api.controller;

import fr.coworkia.api.dto.MyBookingResponse;
import fr.coworkia.api.service.BookingService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/sites/{siteId}/bookings")
public class MyBookingController {

    private final BookingService bookingService;

    public MyBookingController(BookingService bookingService) {this.bookingService = bookingService;}

    @GetMapping("/my-bookings")
    public List<MyBookingResponse> getMyBookings(@PathVariable Long siteId, Authentication authentication) {
        return bookingService.getMyBookings(
            authentication.getName(),
            siteId
        );
    }
}
