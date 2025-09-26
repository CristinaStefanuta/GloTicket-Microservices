package org.example.passenger.service;

import lombok.AllArgsConstructor;
import org.example.passenger.model.Passenger;
import org.example.passenger.repository.PassengerRepository;
import org.example.passenger.exception.PassengerNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PassengerService {
    private PassengerRepository passengerRepository;

    public List<Passenger> getAllPassengers() {
        return passengerRepository.findAll();
    }

    public Passenger getPassengerById(Long id) {
        return passengerRepository.findById(id)
                .orElseThrow(() -> new PassengerNotFoundException(id));
    }
}

