# Movie Ticket Booking System — Spring Boot learning project

## Stack
Java 21, Spring Boot 3.5.3, Spring Web, Spring Data JPA/Hibernate, MySQL, Spring Security (HTTP Basic), Maven.

## Run it
1. Install JDK 21, Maven, and MySQL.
2. Create the database:
   ```sql
   CREATE DATABASE movie_ticket_booking;
   ```
3. Edit `src/main/resources/application.properties`, or set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`.
4. Run:
   ```bash
   mvn clean spring-boot:run
   ```
5. Health check: `GET http://localhost:8080/api/health`

## API examples (Postman)
- `POST /api/movies` JSON: `{"name":"KGF","description":"Action movie","genre":"Action","language":"Kannada","duration":150}`
- `GET /api/movies`
- `POST /api/theaters` JSON: `{"name":"PVR","location":"Mall","city":"Bengaluru"}`
- Create a screen in the database or add a controller for screens, then create seats.
- `POST /api/shows` JSON: `{"movie":{"id":1},"screen":{"id":1},"startTime":"2026-11-15T18:00:00","endTime":"2026-11-15T21:00:00","ticketPrice":200}`
- `POST /api/shows/1/seats/1` creates a show-specific seat record for physical seat 1.
- `GET /api/shows/1/seats`
- `POST /api/bookings` JSON:
  `{"showId":1,"seatIds":[1,2],"customerName":"Praveen","customerEmail":"praveen@example.com"}`
- `GET /api/bookings`

## Important design
Controller receives HTTP requests. Service contains business rules. Repository talks to MySQL through JPA. `BookingService.book()` runs in a transaction and locks selected show-seat rows before checking and changing their status, reducing double-booking risk. The `seatIds` in booking requests are **ShowSeat IDs**, not physical Seat IDs.

## Security and production notes
The included security config uses HTTP Basic as a simple learning baseline. The public API paths are open so the project can be tested easily. Before deployment, replace this with registration/login, BCrypt password storage, JWT authentication, and role-based authorization. Never store plain-text passwords or commit secrets.

This compact runnable baseline deliberately does not claim to include live OTP/email, Redis, Razorpay, QR-code ticket generation, or production-grade JWT. Those require credentials, callback/signature verification, expiry handling, and additional configuration. Add these as separate modules after the core booking flow works.

## Suggested next build stages
1. Add User entity/repository, registration and login using BCrypt.
2. Add JWT filter and USER/ADMIN role checks.
3. Add Redis-backed OTP expiry and email sender.
4. Add Razorpay order creation and verify the payment signature on the server before confirming a booking.
5. Generate QR ticket only after verified payment; validate ticket reference at entry.
6. Add screen/seat CRUD endpoints, DTOs, tests, and Swagger documentation.
