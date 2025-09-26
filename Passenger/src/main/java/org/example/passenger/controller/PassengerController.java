package org.example.passenger.controller;

import lombok.AllArgsConstructor;
import org.example.passenger.model.Passenger;
import org.example.passenger.service.PassengerService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/passengers")
@AllArgsConstructor
public class PassengerController {
    private PassengerService passengerService;

    @GetMapping
    public List<Passenger> getAllPassengers() {
        return passengerService.getAllPassengers();
    }

    @GetMapping("/{id}")
    public Passenger getPassengerById(@PathVariable Long id) {
        return passengerService.getPassengerById(id);
    }
}
