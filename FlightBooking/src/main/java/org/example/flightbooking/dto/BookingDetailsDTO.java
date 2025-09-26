package org.example.flightbooking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.example.flightbooking.model.Booking;

@Data
@AllArgsConstructor
public class BookingDetailsDTO {
    private Booking booking;
    private FlightDTO flight;
    private PassengerDTO passenger;
}
