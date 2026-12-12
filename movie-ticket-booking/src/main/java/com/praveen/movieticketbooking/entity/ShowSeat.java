package com.praveen.movieticketbooking.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity @Table(name="show_seats", uniqueConstraints=@UniqueConstraint(columnNames={"show_id","seat_id"}))
public class ShowSeat {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="show_id") private Show show;
 @ManyToOne(optional=false) @JoinColumn(name="seat_id") private Seat seat;
 @Column(nullable=false) private String status="AVAILABLE";
 public ShowSeat() {}
 public Long getId(){return id;} public Show getShow(){return show;} public void setShow(Show v){show=v;}
 public Seat getSeat(){return seat;} public void setSeat(Seat v){seat=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
}
