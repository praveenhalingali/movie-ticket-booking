package com.praveen.movieticketbooking.repository;
import com.praveen.movieticketbooking.entity.ShowSeat;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;
import java.util.*;
public interface ShowSeatRepository extends JpaRepository<ShowSeat,Long> {
 List<ShowSeat> findByShowId(Long showId);
 @Lock(LockModeType.PESSIMISTIC_WRITE)
 @Query("select ss from ShowSeat ss where ss.id in :ids")
 List<ShowSeat> lockSeats(@Param("ids") List<Long> ids);
}
