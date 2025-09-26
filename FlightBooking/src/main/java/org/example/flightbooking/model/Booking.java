package org.example.flightbooking.model;

import jakarta.persistence.*;
import lombok.Data;
import java.sql.Date;

@Entity
@Data
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private long flightId;

    private long passengerId;

    private Date bookingDate;

    private int totalPrice;
}
