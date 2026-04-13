package com.railway.repository;

import com.railway.model.Cancellation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CancellationRepository extends JpaRepository<Cancellation, Long> {
    Optional<Cancellation> findByBookingId(Long bookingId);
}
