package com.praveen.movieticketbooking.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity @Table(name="movie_shows")
public class Show {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="movie_id") private Movie movie;
 @ManyToOne(optional=false) @JoinColumn(name="screen_id") private Screen screen;
 private LocalDateTime startTime, endTime; private BigDecimal ticketPrice;
 public Show() {}
 public Long getId(){return id;} public Movie getMovie(){return movie;} public void setMovie(Movie v){movie=v;}
 public Screen getScreen(){return screen;} public void setScreen(Screen v){screen=v;}
 public LocalDateTime getStartTime(){return startTime;} public void setStartTime(LocalDateTime v){startTime=v;}
 public LocalDateTime getEndTime(){return endTime;} public void setEndTime(LocalDateTime v){endTime=v;}
 public BigDecimal getTicketPrice(){return ticketPrice;} public void setTicketPrice(BigDecimal v){ticketPrice=v;}
}
