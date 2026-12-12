package com.praveen.movieticketbooking.controller;
import com.praveen.movieticketbooking.entity.Theater;
import com.praveen.movieticketbooking.service.TheaterService;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/theaters")
public class TheaterController {
 private final TheaterService service;
 public TheaterController(TheaterService service){this.service=service;}
 @GetMapping public List<Theater> all(){return service.all();}
 @PostMapping public Theater create(@RequestBody Theater t){return service.save(t);}
}
