package org.aerobook.book.internal;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

record BookingRequest(
    @NotNull UUID flightId,
    @NotBlank String passengerName,
    @Email @NotBlank String passengerEmail,
    @NotBlank String seatNumber
) {}
