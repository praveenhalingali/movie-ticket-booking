package com.praveen.movieticketbooking.repository;
import com.praveen.movieticketbooking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface BookingRepository extends JpaRepository<Booking,Long> {
}
