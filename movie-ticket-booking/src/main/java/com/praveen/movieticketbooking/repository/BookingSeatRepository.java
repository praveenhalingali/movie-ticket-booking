package com.praveen.movieticketbooking.repository;
import com.praveen.movieticketbooking.entity.BookingSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface BookingSeatRepository extends JpaRepository<BookingSeat,Long> {
}
