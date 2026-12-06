package org.aerobook.book.internal;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
class BookingService {
    private final BookingRepository repo;

    BookingService(BookingRepository repo) {
        this.repo = repo;
    }

    @Transactional
    BookingResponse book(BookingRequest req) {
        // Fast-fail check
        if (repo.existsByFlightIdAndSeatNumber(req.flightId(), req.seatNumber())) {
            throw new SeatAlreadyBookedException(req.flightId(), req.seatNumber());
        }

        try {
            var booking = new Booking(
                req.flightId(),
                req.passengerName(),
                req.passengerEmail(),
                req.seatNumber().toUpperCase().trim()
            );
            return BookingResponse.from(repo.save(booking));
        } catch (DataIntegrityViolationException e) {
            // Catches race conditions if two threads pass the fast-fail check at the exact same time
            throw new SeatAlreadyBookedException(req.flightId(), req.seatNumber());
        }
    }

    @Transactional(readOnly = true)
    BookingResponse get(UUID id) {
        return repo.findById(id)
            .map(BookingResponse::from)
            .orElseThrow(() -> new RuntimeException("Booking not found: " + id));
    }
}
