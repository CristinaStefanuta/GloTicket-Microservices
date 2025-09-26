package org.example.flightbooking.dto;

import lombok.Data;

@Data
public class PassengerDTO {
    private long id;
    private String firstName;
    private String lastName;
    private String email;
}
