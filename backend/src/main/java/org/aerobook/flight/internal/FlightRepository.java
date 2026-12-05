package org.aerobook.flight.internal;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;

interface FlightRepository extends JpaRepository<Flight, UUID> {
    @Query("""
        select f from Flight f
        where (:origin is null or f.origin = :origin)
            and (:destination is null or f.destination = :destination)
        order by f.departureAt
        """)
    List<Flight> search(@Param("origin") String origin, @Param("destination") String destination);
}
