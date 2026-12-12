package com.praveen.movieticketbooking.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity @Table(name="seats")
public class Seat {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String seatNumber; private String seatType;
 @ManyToOne(optional=false) @JoinColumn(name="screen_id") private Screen screen;
 public Seat() {}
 public Long getId(){return id;} public String getSeatNumber(){return seatNumber;} public void setSeatNumber(String v){seatNumber=v;}
 public String getSeatType(){return seatType;} public void setSeatType(String v){seatType=v;}
 public Screen getScreen(){return screen;} public void setScreen(Screen v){screen=v;}
}
