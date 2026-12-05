package org.aerobook.flight.internal;

import java.time.Instant;
import java.util.UUID;

record FlightResponse(UUID id, String airline, String flightNumber, String origin,
                      String destination, Instant departureAt, Instant arrivalAt, int totalSeats) {
    static FlightResponse from(Flight f) {
        return new FlightResponse(f.id(), f.airline(), f.flightNumber(), f.origin(),
                f.destination(), f.departureAt(), f.arrivalAt(), f.totalSeats());
    }
}
