package com.praveen.movieticketbooking.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity @Table(name="screens")
public class Screen {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String screenName; private Integer totalSeats;
 @ManyToOne(optional=false) @JoinColumn(name="theater_id") private Theater theater;
 public Screen() {}
 public Long getId(){return id;} public String getScreenName(){return screenName;} public void setScreenName(String v){screenName=v;}
 public Integer getTotalSeats(){return totalSeats;} public void setTotalSeats(Integer v){totalSeats=v;}
 public Theater getTheater(){return theater;} public void setTheater(Theater v){theater=v;}
}
