package com.praveen.movieticketbooking.repository;
import com.praveen.movieticketbooking.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PaymentRepository extends JpaRepository<Payment,Long> {
}
