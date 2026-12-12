package com.praveen.movieticketbooking.service;
import com.praveen.movieticketbooking.entity.*;
import com.praveen.movieticketbooking.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
@Service
public class BookingService {
 private final BookingRepository bookings; private final BookingSeatRepository bookingSeats;
 private final ShowRepository shows; private final ShowSeatRepository showSeats;
 public BookingService(BookingRepository b,BookingSeatRepository bs,ShowRepository s,ShowSeatRepository ss){
  bookings=b;bookingSeats=bs;shows=s;showSeats=ss;
 }
 @Transactional
 public Booking book(Long showId,List<Long> seatIds,String name,String email){
  if(seatIds==null||seatIds.isEmpty()) throw new IllegalArgumentException("Select at least one seat");
  if(new HashSet<>(seatIds).size()!=seatIds.size()) throw new IllegalArgumentException("Duplicate seat IDs");
  Show show=shows.findById(showId).orElseThrow(()->new NoSuchElementException("Show not found"));
  List<ShowSeat> locked=showSeats.lockSeats(seatIds);
  if(locked.size()!=seatIds.size()) throw new IllegalArgumentException("One or more seats do not exist");
  for(ShowSeat seat:locked){
   if(!seat.getShow().getId().equals(showId)) throw new IllegalArgumentException("Seat does not belong to this show");
   if(!"AVAILABLE".equals(seat.getStatus())) throw new IllegalStateException("Seat is already booked: "+seat.getSeat().getSeatNumber());
  }
  Booking b=new Booking(); b.setShow(show); b.setCustomerName(name); b.setCustomerEmail(email);
  b.setBookingReference("MTB-"+UUID.randomUUID().toString().substring(0,8).toUpperCase());
  b.setStatus("CONFIRMED"); b.setBookingTime(LocalDateTime.now());
  b.setTotalAmount(show.getTicketPrice().multiply(BigDecimal.valueOf(locked.size())));
  b=bookings.save(b);
  for(ShowSeat seat:locked){seat.setStatus("BOOKED"); BookingSeat bs=new BookingSeat();bs.setBooking(b);bs.setShowSeat(seat);bookingSeats.save(bs);}
  return b;
 }
 public List<Booking> all(){return bookings.findAll();}
 public Booking get(Long id){return bookings.findById(id).orElseThrow(()->new NoSuchElementException("Booking not found"));}
}
