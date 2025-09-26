package org.example.flight.model;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Date;
import java.sql.Time;

@Entity
@Data
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private Time departureTime;

    private Time arrivalTime;

    private Date departureDate;

    private Date arrivalDate;
}
