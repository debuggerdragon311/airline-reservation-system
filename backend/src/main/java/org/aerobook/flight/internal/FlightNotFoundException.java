package org.aerobook.flight.internal;

import java.util.UUID;

class FlightNotFoundException extends RuntimeException {
    FlightNotFoundException(UUID id) { super("Flight not found: " + id); }
}
