package org.aerobook.flight.internal;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "flight")
class Flight {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String airline;
    private String flightNumber;
    private String origin;
    private String destination;
    private Instant departureAt;
    private Instant arrivalAt;
    private int totalSeats;

    protected Flight() {}

    UUID id() { return id; }
    String airline() { return airline; }
    String flightNumber() { return flightNumber; }
    String origin() { return origin; }
    String destination() { return destination; }
    Instant departureAt() { return departureAt; }
    Instant arrivalAt() { return arrivalAt; }
    int totalSeats() { return totalSeats; }
}
