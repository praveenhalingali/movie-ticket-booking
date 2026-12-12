package com.praveen.movieticketbooking.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity @Table(name="theaters")
public class Theater {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String name, location, city;
 public Theater() {}
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getLocation(){return location;} public void setLocation(String v){location=v;}
 public String getCity(){return city;} public void setCity(String v){city=v;}
}
