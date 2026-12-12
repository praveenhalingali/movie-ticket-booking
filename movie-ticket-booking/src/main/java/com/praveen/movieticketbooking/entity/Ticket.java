package com.praveen.movieticketbooking.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity @Table(name="tickets")
public class Ticket {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @OneToOne(optional=false) @JoinColumn(name="booking_id",unique=true) private Booking booking;
 @Column(unique=true) private String ticketReference; private boolean used;
 public Ticket() {}
 public Long getId(){return id;} public Booking getBooking(){return booking;} public void setBooking(Booking v){booking=v;}
 public String getTicketReference(){return ticketReference;} public void setTicketReference(String v){ticketReference=v;}
 public boolean isUsed(){return used;} public void setUsed(boolean v){used=v;}
}
