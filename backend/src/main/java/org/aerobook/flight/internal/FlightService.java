package org.aerobook.flight.internal;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
@Transactional(readOnly = true)
class FlightService {
    private final FlightRepository repo;
    FlightService(FlightRepository repo) { this.repo = repo; }

    List<FlightResponse> search(String origin, String destination) {
        return repo.search(norm(origin), norm(destination)).stream().map(FlightResponse::from).toList();
    }

    FlightResponse get(UUID id) {
        return repo.findById(id).map(FlightResponse::from)
                .orElseThrow(() -> new FlightNotFoundException(id));
    }

    private static String norm(String s) { return (s == null || s.isBlank()) ? null : s.trim().toUpperCase(); }
}
