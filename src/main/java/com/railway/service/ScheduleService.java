package com.railway.service;

import com.railway.model.Schedule;
import com.railway.model.Station;
import com.railway.repository.ScheduleRepository;
import com.railway.repository.StationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final StationRepository stationRepository;

    public List<Schedule> searchTrains(String sourceCode, String destCode, LocalDate date) {
        Station source = stationRepository.findByCode(sourceCode)
                .orElseThrow(() -> new IllegalArgumentException("Source station not found: " + sourceCode));
        Station dest = stationRepository.findByCode(destCode)
                .orElseThrow(() -> new IllegalArgumentException("Destination station not found: " + destCode));
        return scheduleRepository.findAvailableSchedules(source, dest, date);
    }

    public Schedule findById(Long id) {
        return scheduleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Schedule not found: " + id));
    }

    @Transactional
    public void decrementSeat(Long scheduleId, String seatClass) {
        Schedule schedule = findById(scheduleId);
        switch (seatClass) {
            case "SLEEPER" -> schedule.setAvailableSleeper(schedule.getAvailableSleeper() - 1);
            case "AC_3"    -> schedule.setAvailable3AC(schedule.getAvailable3AC() - 1);
            case "AC_2"    -> schedule.setAvailable2AC(schedule.getAvailable2AC() - 1);
            case "AC_1"    -> schedule.setAvailable1AC(schedule.getAvailable1AC() - 1);
        }
        scheduleRepository.save(schedule);
    }

    @Transactional
    public void incrementSeat(Long scheduleId, String seatClass) {
        Schedule schedule = findById(scheduleId);
        switch (seatClass) {
            case "SLEEPER" -> schedule.setAvailableSleeper(schedule.getAvailableSleeper() + 1);
            case "AC_3"    -> schedule.setAvailable3AC(schedule.getAvailable3AC() + 1);
            case "AC_2"    -> schedule.setAvailable2AC(schedule.getAvailable2AC() + 1);
            case "AC_1"    -> schedule.setAvailable1AC(schedule.getAvailable1AC() + 1);
        }
        scheduleRepository.save(schedule);
    }

    public List<Schedule> findAll() {
        return scheduleRepository.findAll();
    }

    @Transactional
    public Schedule save(Schedule schedule) {
        return scheduleRepository.save(schedule);
    }

    @Transactional
    public void delete(Long id) {
        scheduleRepository.deleteById(id);
    }
}
