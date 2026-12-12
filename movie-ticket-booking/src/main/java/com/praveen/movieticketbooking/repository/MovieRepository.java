package com.praveen.movieticketbooking.repository;
import com.praveen.movieticketbooking.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MovieRepository extends JpaRepository<Movie,Long> {
}
