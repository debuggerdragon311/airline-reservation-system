package org.aerobook.flight.internal;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
class FlightExceptionHandler {
    @ExceptionHandler(FlightNotFoundException.class)
    ProblemDetail notFound(FlightNotFoundException e) {
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
        pd.setTitle("Flight not found");
        return pd;
    }
}
