package com.praveen.movieticketbooking.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity @Table(name="booking_seats")
public class BookingSeat {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="booking_id") private Booking booking;
 @ManyToOne(optional=false) @JoinColumn(name="show_seat_id") private ShowSeat showSeat;
 public BookingSeat() {}
 public Long getId(){return id;} public Booking getBooking(){return booking;} public void setBooking(Booking v){booking=v;}
 public ShowSeat getShowSeat(){return showSeat;} public void setShowSeat(ShowSeat v){showSeat=v;}
}
