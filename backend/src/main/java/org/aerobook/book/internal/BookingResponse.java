package org.aerobook.book.internal;

import java.time.Instant;
import java.util.UUID;

record BookingResponse(
    UUID id,
    UUID flightId,
    String passengerName,
    String passengerEmail,
    String seatNumber,
    String status,
    Instant createdAt
) {
    static BookingResponse from(Booking b) {
        return new BookingResponse(
            b.id(),
            b.flightId(),
            b.passengerName(),
            b.passengerEmail(),
            b.seatNumber(),
            b.status(),
            b.createdAt()
        );
    }
}
