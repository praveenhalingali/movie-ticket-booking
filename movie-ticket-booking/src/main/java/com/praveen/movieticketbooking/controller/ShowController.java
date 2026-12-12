package com.praveen.movieticketbooking.controller;
import com.praveen.movieticketbooking.entity.*;
import com.praveen.movieticketbooking.service.ShowService;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/shows")
public class ShowController {
 private final ShowService service;
 public ShowController(ShowService service){this.service=service;}
 @GetMapping public List<Show> all(){return service.all();}
 @PostMapping public Show create(@RequestBody Show show){return service.create(show);}
 @GetMapping("/{id}/seats") public List<ShowSeat> seats(@PathVariable Long id){return service.available(id);}
 @PostMapping("/{showId}/seats/{seatId}") public ShowSeat addSeat(@PathVariable Long showId,@PathVariable Long seatId){return service.addSeat(showId,seatId);}
}
