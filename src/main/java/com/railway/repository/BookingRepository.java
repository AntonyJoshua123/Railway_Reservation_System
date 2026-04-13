package com.railway.repository;

import com.railway.model.Booking;
import com.railway.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    Optional<Booking> findByPnr(String pnr);
    List<Booking> findByUserOrderByBookingDateDesc(User user);
    List<Booking> findByScheduleId(Long scheduleId);
    long countByScheduleIdAndSeatClass(Long scheduleId, Booking.SeatClass seatClass);
}
