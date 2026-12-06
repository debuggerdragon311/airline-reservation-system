package org.aerobook.book.internal;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

interface BookingRepository extends JpaRepository<Booking, UUID> {
    List<Booking> findByFlightId(UUID flightId);
    boolean existsByFlightIdAndSeatNumber(UUID flightId, String seatNumber);
}
