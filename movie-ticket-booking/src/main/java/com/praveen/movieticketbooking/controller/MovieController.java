package com.praveen.movieticketbooking.controller;
import com.praveen.movieticketbooking.entity.Movie;
import com.praveen.movieticketbooking.service.MovieService;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/movies")
public class MovieController {
 private final MovieService service;
 public MovieController(MovieService service){this.service=service;}
 @GetMapping public List<Movie> all(){return service.all();}
 @GetMapping("/{id}") public Movie get(@PathVariable Long id){return service.get(id);}
 @PostMapping public Movie create(@RequestBody Movie movie){return service.save(movie);}
 @PutMapping("/{id}") public Movie update(@PathVariable Long id,@RequestBody Movie input){
  Movie m=service.get(id); m.setName(input.getName()); m.setDescription(input.getDescription());
  m.setGenre(input.getGenre()); m.setLanguage(input.getLanguage()); m.setDuration(input.getDuration());
  m.setReleaseDate(input.getReleaseDate()); m.setImageUrl(input.getImageUrl()); return service.save(m);
 }
 @DeleteMapping("/{id}") public Map<String,String> delete(@PathVariable Long id){service.delete(id);return Map.of("message","Movie deleted");}
}
