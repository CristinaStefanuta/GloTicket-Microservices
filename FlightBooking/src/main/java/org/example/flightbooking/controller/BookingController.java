package org.example.flightbooking.controller;

import org.example.flightbooking.dto.BookingDetailsDTO;
import org.example.flightbooking.service.BookingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/passengerId/{passengerId}")
    public List<BookingDetailsDTO> getBookingsByPassengerId(@PathVariable Long passengerId) {
        return bookingService.getBookingsByPassengerId(passengerId);
    }

    @GetMapping("/{bookingId}")
    public BookingDetailsDTO getBookingById(@PathVariable Long bookingId) {
        return bookingService.getBookingById(bookingId);
    }
}
