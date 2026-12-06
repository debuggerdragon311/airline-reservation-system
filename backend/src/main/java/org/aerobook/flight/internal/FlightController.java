package org.aerobook.flight.internal;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/v1/flights")
class FlightController {
    private final FlightService service;
    FlightController(FlightService service) { this.service = service; }

    @GetMapping
    List<FlightResponse> search(@RequestParam(required = false) String origin,
                                @RequestParam(required = false) String destination) {
        return service.search(origin, destination);
    }

    @GetMapping("/{id}")
    FlightResponse get(@PathVariable UUID id) { return service.get(id); }
}
