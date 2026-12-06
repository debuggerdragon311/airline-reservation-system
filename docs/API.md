> All of these endpoints are live and running on `http://localhost:8080`

### flight search
- **Returns the complete flight catalog**
  - `GET /api/v1/flights`

- **Returns all departures from Hyderabad**
  - `GET /api/v1/flights?origin=HYD`

- **Returns direct flights between Bangalore and Delhi**
  - `GET /api/v1/flights?origin=BLR&destination=DEL`

- **Returns single flight details (or RFC 7807 404 Not Found)**
  - `GET /api/v1/flights/{id}`

### flight book
- **Reserve a seat (concurrency-protected)**
  - `POST /api/v1/bookings`
  - *Status:* `201 Created` on success, or `409 Conflict` if the seat is already taken.
  - *Payload:*
    ```json
    {
      "flightId": "c4766e3f-6b43-4347-9b58-6bd30931dce9",
      "passengerName": "Rohani Verma",
      "passengerEmail": "rohani.verma@example.com",
      "seatNumber": "12A"
    }
    ```

- **Get booking details by ID**
  - `GET /api/v1/bookings/{id}`
