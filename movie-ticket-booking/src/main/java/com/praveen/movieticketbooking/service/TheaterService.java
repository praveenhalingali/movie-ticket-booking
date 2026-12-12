package com.praveen.movieticketbooking.service;
import com.praveen.movieticketbooking.entity.Theater;
import com.praveen.movieticketbooking.repository.TheaterRepository;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class TheaterService {
 private final TheaterRepository repo;
 public TheaterService(TheaterRepository repo){this.repo=repo;}
 public List<Theater> all(){return repo.findAll();}
 public Theater save(Theater t){return repo.save(t);}
}
