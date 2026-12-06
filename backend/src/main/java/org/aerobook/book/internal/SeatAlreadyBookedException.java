package org.aerobook.book.internal;

import java.util.UUID;

class SeatAlreadyBookedException extends RuntimeException {
    SeatAlreadyBookedException(UUID flightId, String seatNumber) {
        super("Seat " + seatNumber + " is already booked for flight " + flightId);
    }
}
