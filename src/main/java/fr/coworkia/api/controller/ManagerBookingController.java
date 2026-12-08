package fr.coworkia.api.controller;

import fr.coworkia.api.dto.BookingResponse;
import fr.coworkia.api.service.BookingService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/manager/bookings")
public class ManagerBookingController {

    private final BookingService bookingService;

    public ManagerBookingController(BookingService bookingService) {this.bookingService = bookingService;}

    @GetMapping
    public List<BookingResponse> getAllBookings() {
        return bookingService.getAllBookings();
    }
}
