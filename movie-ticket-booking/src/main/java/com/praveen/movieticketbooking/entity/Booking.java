package com.praveen.movieticketbooking.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity @Table(name="bookings")
public class Booking {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true) private String bookingReference;
 @ManyToOne(optional=false) @JoinColumn(name="show_id") private Show show;
 private String customerName, customerEmail, status;
 private BigDecimal totalAmount; private LocalDateTime bookingTime;
 public Booking() {}
 public Long getId(){return id;} public String getBookingReference(){return bookingReference;} public void setBookingReference(String v){bookingReference=v;}
 public Show getShow(){return show;} public void setShow(Show v){show=v;}
 public String getCustomerName(){return customerName;} public void setCustomerName(String v){customerName=v;}
 public String getCustomerEmail(){return customerEmail;} public void setCustomerEmail(String v){customerEmail=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public BigDecimal getTotalAmount(){return totalAmount;} public void setTotalAmount(BigDecimal v){totalAmount=v;}
 public LocalDateTime getBookingTime(){return bookingTime;} public void setBookingTime(LocalDateTime v){bookingTime=v;}
}
