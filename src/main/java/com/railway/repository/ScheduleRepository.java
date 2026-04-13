package com.railway.repository;

import com.railway.model.Schedule;
import com.railway.model.Station;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    @Query("SELECT s FROM Schedule s WHERE s.sourceStation = :source " +
           "AND s.destinationStation = :destination AND s.travelDate = :date " +
           "AND s.status != 'CANCELLED' AND s.train.active = true")
    List<Schedule> findAvailableSchedules(
            @Param("source") Station source,
            @Param("destination") Station destination,
            @Param("date") LocalDate date);

    List<Schedule> findByTrainIdAndTravelDate(Long trainId, LocalDate travelDate);

    List<Schedule> findByTravelDateBetween(LocalDate start, LocalDate end);
}
