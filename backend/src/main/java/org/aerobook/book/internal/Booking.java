package org.aerobook.book.internal;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "booking")
class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "flight_id", nullable = false)
    private UUID flightId;

    @Column(name = "passenger_name", nullable = false)
    private String passengerName;

    @Column(name = "passenger_email", nullable = false)
    private String passengerEmail;

    @Column(name = "seat_number", nullable = false)
    private String seatNumber;

    @Column(nullable = false)
    private String status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    protected Booking() {}

    Booking(UUID flightId, String passengerName, String passengerEmail, String seatNumber) {
        this.flightId = flightId;
        this.passengerName = passengerName;
        this.passengerEmail = passengerEmail;
        this.seatNumber = seatNumber;
        this.status = "CONFIRMED";
        this.createdAt = Instant.now();
    }

    UUID id() { return id; }
    UUID flightId() { return flightId; }
    String passengerName() { return passengerName; }
    String passengerEmail() { return passengerEmail; }
    String seatNumber() { return seatNumber; }
    String status() { return status; }
    Instant createdAt() { return createdAt; }
}
