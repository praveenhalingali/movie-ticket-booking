package com.praveen.movieticketbooking.service;
import com.praveen.movieticketbooking.entity.*;
import com.praveen.movieticketbooking.repository.*;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class ShowService {
 private final ShowRepository shows; private final ShowSeatRepository showSeats; private final SeatRepository seats;
 public ShowService(ShowRepository s,ShowSeatRepository ss,SeatRepository seats){this.shows=s;this.showSeats=ss;this.seats=seats;}
 public List<Show> all(){return shows.findAll();}
 public Show create(Show show){return shows.save(show);}
 public List<ShowSeat> available(Long showId){return showSeats.findByShowId(showId).stream().filter(s->"AVAILABLE".equals(s.getStatus())).toList();}
 public ShowSeat addSeat(Long showId,Long seatId){
  Show show=shows.findById(showId).orElseThrow(()->new NoSuchElementException("Show not found"));
  Seat seat=seats.findById(seatId).orElseThrow(()->new NoSuchElementException("Seat not found"));
  ShowSeat ss=new ShowSeat(); ss.setShow(show); ss.setSeat(seat); ss.setStatus("AVAILABLE"); return showSeats.save(ss);
 }
}
