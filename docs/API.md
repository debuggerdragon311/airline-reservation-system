- All of these are live and running on http://localhost:8080/ ~~

==>> Returns the complete flight catalog.
    - GET /api/flights

==>> Returns all departures from Hyderabad.
    - GET /api/flights?origin=HYD

==>> Returns direct flights between Bangalore and Delhi.
    - GET /api/flights?origin=BLR&destination=DEL

==>> Returns single flight details (or RFC 7807 404 Not Found).
    - GET /api/flights/{id}
