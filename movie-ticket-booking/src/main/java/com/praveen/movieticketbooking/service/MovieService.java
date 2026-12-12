package com.praveen.movieticketbooking.service;
import com.praveen.movieticketbooking.entity.Movie;
import com.praveen.movieticketbooking.repository.MovieRepository;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class MovieService {
 private final MovieRepository repo;
 public MovieService(MovieRepository repo){this.repo=repo;}
 public List<Movie> all(){return repo.findAll();}
 public Movie get(Long id){return repo.findById(id).orElseThrow(()->new NoSuchElementException("Movie not found: "+id));}
 public Movie save(Movie movie){return repo.save(movie);}
 public void delete(Long id){repo.delete(get(id));}
}
