package org.example.flightbooking.service;

import lombok.AllArgsConstructor;
import org.example.flightbooking.model.Booking;
import org.example.flightbooking.repository.BookingRepository;
import org.example.flightbooking.exception.BookingNotFoundException;
import org.example.flightbooking.dto.BookingDetailsDTO;
import org.example.flightbooking.dto.FlightDTO;
import org.example.flightbooking.dto.PassengerDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
@AllArgsConstructor
public class BookingService {
    private final BookingRepository bookingRepository;
    private final RestTemplate restTemplate;

    private static final String flightServiceUrl = "http://localhost:8080";
    private static final String passengerServiceUrl = "http://localhost:8081";

    private FlightDTO fetchFlight(Long flightId) {
        try {
            return restTemplate.getForObject(flightServiceUrl + "/flights/" + flightId, FlightDTO.class);
        } catch (Exception e) {
            return null;
        }
    }

    private PassengerDTO fetchPassenger(Long passengerId) {
        try {
            return restTemplate.getForObject(passengerServiceUrl + "/passengers/" + passengerId, PassengerDTO.class);
        } catch (Exception e) {
            return null;
        }
    }

    public List<BookingDetailsDTO> getBookingsByPassengerId(Long passengerId) {
        List<Booking> bookings = bookingRepository.findByPassengerId(passengerId);
        return bookings.stream()
            .map(b -> new BookingDetailsDTO(b, fetchFlight(b.getFlightId()), fetchPassenger(b.getPassengerId())))
            .toList();
    }

    public BookingDetailsDTO getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
            .orElseThrow(() -> new BookingNotFoundException(id));
        return new BookingDetailsDTO(booking, fetchFlight(booking.getFlightId()), fetchPassenger(booking.getPassengerId()));
    }
}
