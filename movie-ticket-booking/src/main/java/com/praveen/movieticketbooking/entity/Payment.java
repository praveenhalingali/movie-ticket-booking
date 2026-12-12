package com.praveen.movieticketbooking.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity @Table(name="payments")
public class Payment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @OneToOne(optional=false) @JoinColumn(name="booking_id",unique=true) private Booking booking;
 private String providerOrderId, providerPaymentId, status; private BigDecimal amount;
 public Payment() {}
 public Long getId(){return id;} public Booking getBooking(){return booking;} public void setBooking(Booking v){booking=v;}
 public String getProviderOrderId(){return providerOrderId;} public void setProviderOrderId(String v){providerOrderId=v;}
 public String getProviderPaymentId(){return providerPaymentId;} public void setProviderPaymentId(String v){providerPaymentId=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal v){amount=v;}
}
