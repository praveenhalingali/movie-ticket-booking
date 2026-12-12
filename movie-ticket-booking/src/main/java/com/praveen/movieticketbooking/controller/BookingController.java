package com.praveen.movieticketbooking.controller;
import com.praveen.movieticketbooking.entity.Booking;
import com.praveen.movieticketbooking.service.BookingService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/bookings")
public class BookingController {
 private final BookingService service;
 public BookingController(BookingService service){this.service=service;}
 public record BookingRequest(@NotNull Long showId,@NotEmpty List<Long> seatIds,@NotBlank String customerName,@Email @NotBlank String customerEmail){}
 @PostMapping public ResponseEntity<Booking> book(@Valid @RequestBody BookingRequest r){
  return ResponseEntity.status(HttpStatus.CREATED).body(service.book(r.showId(),r.seatIds(),r.customerName(),r.customerEmail()));
 }
 @GetMapping public List<Booking> all(){return service.all();}
 @GetMapping("/{id}") public Booking get(@PathVariable Long id){return service.get(id);}
}
