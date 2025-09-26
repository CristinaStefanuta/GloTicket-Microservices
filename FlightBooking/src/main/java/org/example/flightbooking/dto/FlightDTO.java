package org.example.flightbooking.dto;

import java.sql.Date;
import java.sql.Time;

public class FlightDTO {
    private long id;
    private Time departureTime;
    private Time arrivalTime;
    private Date departureDate;
    private Date arrivalDate;

    public FlightDTO() {}

    public FlightDTO(long id, Time departureTime, Time arrivalTime, Date departureDate, Date arrivalDate) {
        this.id = id;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureDate = departureDate;
        this.arrivalDate = arrivalDate;
    }

    public long getId() { return id; }
    public Time getDepartureTime() { return departureTime; }
    public Time getArrivalTime() { return arrivalTime; }
    public Date getDepartureDate() { return departureDate; }
    public Date getArrivalDate() { return arrivalDate; }

    public void setId(long id) { this.id = id; }
    public void setDepartureTime(Time departureTime) { this.departureTime = departureTime; }
    public void setArrivalTime(Time arrivalTime) { this.arrivalTime = arrivalTime; }
    public void setDepartureDate(Date departureDate) { this.departureDate = departureDate; }
    public void setArrivalDate(Date arrivalDate) { this.arrivalDate = arrivalDate; }
}

