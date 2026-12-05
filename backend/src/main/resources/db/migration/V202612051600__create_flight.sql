CREATE TABLE flight (
    id            uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    airline       varchar(64)  NOT NULL,
    flight_number varchar(16)  NOT NULL,
    origin        varchar(3)      NOT NULL,
    destination   varchar(3)      NOT NULL,
    departure_at  timestamptz  NOT NULL,
    arrival_at    timestamptz  NOT NULL,
    total_seats   int          NOT NULL CHECK (total_seats > 0),
    CHECK (origin <> destination),
    CHECK (arrival_at > departure_at)
);
CREATE INDEX idx_flight_route ON flight (origin, destination, departure_at);
