package org.aerobook.book.internal;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/bookings")
class BookingController {
    private final BookingService service;

    BookingController(BookingService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    BookingResponse create(@Valid @RequestBody BookingRequest req) {
        return service.book(req);
    }

    @GetMapping("/{id}")
    BookingResponse get(@PathVariable UUID id) {
        return service.get(id);
    }
}
