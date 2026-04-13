package com.railway.service;

import com.railway.dto.BookingDto;
import com.railway.dto.PassengerDto;
import com.railway.model.*;
import com.railway.repository.BookingRepository;
import com.railway.repository.CancellationRepository;
import com.railway.util.PNRGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final CancellationRepository cancellationRepository;
    private final ScheduleService scheduleService;
    private final UserService userService;
    private final PNRGenerator pnrGenerator;

    @Transactional
    public Booking book(BookingDto dto, String username) {
        User user = userService.findByUsername(username);
        Schedule schedule = scheduleService.findById(dto.getScheduleId());

        // Check availability
        int available = getAvailableSeats(schedule, dto.getSeatClass());
        if (available < dto.getPassengers().size()) {
            throw new IllegalStateException("Not enough seats available");
        }

        double farePerPerson = getFare(schedule.getTrain(), dto.getSeatClass());
        double totalFare = farePerPerson * dto.getPassengers().size();

        Booking booking = Booking.builder()
                .pnr(pnrGenerator.generate())
                .user(user)
                .schedule(schedule)
                .seatClass(dto.getSeatClass())
                .totalFare(totalFare)
                .status(Booking.BookingStatus.CONFIRMED)
                .contactEmail(dto.getContactEmail())
                .contactPhone(dto.getContactPhone())
                .build();

        List<Passenger> passengers = new ArrayList<>();
        for (PassengerDto p : dto.getPassengers()) {
            Passenger passenger = Passenger.builder()
                    .name(p.getName())
                    .age(p.getAge())
                    .gender(p.getGender())
                    .idProofType(p.getIdProofType())
                    .idProofNumber(p.getIdProofNumber())
                    .berthPreference(p.getBerthPreference())
                    .status(Passenger.PassengerStatus.CONFIRMED)
                    .booking(booking)
                    .build();
            passengers.add(passenger);
        }
        booking.setPassengers(passengers);

        Booking saved = bookingRepository.save(booking);

        // Decrement seats for each passenger
        for (int i = 0; i < dto.getPassengers().size(); i++) {
            scheduleService.decrementSeat(schedule.getId(), dto.getSeatClass().name());
        }

        return saved;
    }

    @Transactional
    public Cancellation cancel(String pnr, String username) {
        Booking booking = findByPnr(pnr);

        if (!booking.getUser().getUsername().equals(username)) {
            throw new SecurityException("Unauthorized cancellation attempt");
        }
        if (booking.getStatus() == Booking.BookingStatus.CANCELLED) {
            throw new IllegalStateException("Booking already cancelled");
        }

        booking.setStatus(Booking.BookingStatus.CANCELLED);
        booking.getPassengers().forEach(p -> p.setStatus(Passenger.PassengerStatus.CANCELLED));

        // Calculate refund
        LocalDate travelDate = booking.getSchedule().getTravelDate();
        long daysToTravel = LocalDate.now().until(travelDate).getDays();
        int refundPct = calculateRefundPercentage(daysToTravel);
        double refundAmount = booking.getTotalFare() * refundPct / 100.0;
        double charges = booking.getTotalFare() - refundAmount;

        Cancellation cancellation = Cancellation.builder()
                .booking(booking)
                .cancellationDate(LocalDateTime.now())
                .refundAmount(refundAmount)
                .cancellationCharges(charges)
                .refundPercentage(refundPct)
                .refundStatus(Cancellation.RefundStatus.PENDING)
                .build();

        bookingRepository.save(booking);
        Cancellation saved = cancellationRepository.save(cancellation);

        // Restore seats
        int count = booking.getPassengers().size();
        for (int i = 0; i < count; i++) {
            scheduleService.incrementSeat(booking.getSchedule().getId(), booking.getSeatClass().name());
        }

        return saved;
    }

    public Booking findByPnr(String pnr) {
        return bookingRepository.findByPnr(pnr)
                .orElseThrow(() -> new IllegalArgumentException("PNR not found: " + pnr));
    }

    public List<Booking> findByUsername(String username) {
        User user = userService.findByUsername(username);
        return bookingRepository.findByUserOrderByBookingDateDesc(user);
    }

    public List<Booking> findAll() {
        return bookingRepository.findAll();
    }

    private int getAvailableSeats(Schedule schedule, Booking.SeatClass seatClass) {
        return switch (seatClass) {
            case SLEEPER -> schedule.getAvailableSleeper();
            case AC_3    -> schedule.getAvailable3AC();
            case AC_2    -> schedule.getAvailable2AC();
            case AC_1    -> schedule.getAvailable1AC();
        };
    }

    private double getFare(Train train, Booking.SeatClass seatClass) {
        return switch (seatClass) {
            case SLEEPER -> train.getFareSleeper();
            case AC_3    -> train.getFare3AC();
            case AC_2    -> train.getFare2AC();
            case AC_1    -> train.getFare1AC();
        };
    }

    private int calculateRefundPercentage(long daysToTravel) {
        if (daysToTravel >= 7)  return 90;
        if (daysToTravel >= 3)  return 75;
        if (daysToTravel >= 1)  return 50;
        return 0;
    }
}
