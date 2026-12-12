package com.praveen.movieticketbooking.repository;
import com.praveen.movieticketbooking.entity.Theater;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TheaterRepository extends JpaRepository<Theater,Long> {
}
