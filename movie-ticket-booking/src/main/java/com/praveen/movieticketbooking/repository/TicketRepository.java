package com.praveen.movieticketbooking.repository;
import com.praveen.movieticketbooking.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TicketRepository extends JpaRepository<Ticket,Long> {
}
