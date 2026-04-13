package com.railway.controller;

import com.railway.dto.BookingDto;
import com.railway.dto.TrainSearchDto;
import com.railway.model.*;
import com.railway.service.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.security.Principal;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class TrainController {

    private final ScheduleService scheduleService;
    private final StationService stationService;
    private final BookingService bookingService;

    @GetMapping("/trains/search")
    public String searchForm(Model model) {
        model.addAttribute("searchDto", new TrainSearchDto());
        model.addAttribute("stations", stationService.findAll());
        return "passenger/search";
    }

    @PostMapping("/trains/search")
    public String searchTrains(@Valid @ModelAttribute("searchDto") TrainSearchDto dto,
                               BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("stations", stationService.findAll());
            return "passenger/search";
        }
        try {
            List<Schedule> schedules = scheduleService.searchTrains(
                    dto.getSourceCode(), dto.getDestinationCode(), dto.getTravelDate());
            model.addAttribute("schedules", schedules);
            model.addAttribute("searchDto", dto);
            model.addAttribute("stations", stationService.findAll());
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("stations", stationService.findAll());
        }
        return "passenger/search";
    }

    @GetMapping("/booking/new")
    public String bookingForm(@RequestParam Long scheduleId, Model model) {
        Schedule schedule = scheduleService.findById(scheduleId);
        model.addAttribute("schedule", schedule);
        model.addAttribute("bookingDto", new BookingDto());
        model.addAttribute("seatClasses", Booking.SeatClass.values());
        return "passenger/booking-form";
    }

    @PostMapping("/booking/confirm")
    public String confirmBooking(@Valid @ModelAttribute("bookingDto") BookingDto dto,
                                 BindingResult result,
                                 Principal principal,
                                 RedirectAttributes redirectAttributes,
                                 Model model) {
        if (result.hasErrors()) {
            model.addAttribute("schedule", scheduleService.findById(dto.getScheduleId()));
            model.addAttribute("seatClasses", Booking.SeatClass.values());
            return "passenger/booking-form";
        }
        try {
            Booking booking = bookingService.book(dto, principal.getName());
            redirectAttributes.addFlashAttribute("successMessage",
                    "Booking confirmed! Your PNR is: " + booking.getPnr());
            return "redirect:/booking/" + booking.getPnr();
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/booking/new?scheduleId=" + dto.getScheduleId();
        }
    }

    @GetMapping("/booking/{pnr}")
    public String viewBooking(@PathVariable String pnr, Model model, Principal principal) {
        Booking booking = bookingService.findByPnr(pnr);
        // Allow owner or admin
        if (!booking.getUser().getUsername().equals(principal.getName())) {
            return "redirect:/dashboard";
        }
        model.addAttribute("booking", booking);
        return "passenger/booking-detail";
    }

    @GetMapping("/pnr")
    public String pnrSearch() {
        return "passenger/pnr-search";
    }

    @PostMapping("/pnr")
    public String pnrStatus(@RequestParam String pnr, Model model) {
        try {
            Booking booking = bookingService.findByPnr(pnr);
            model.addAttribute("booking", booking);
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", "PNR not found: " + pnr);
        }
        return "passenger/pnr-search";
    }

    @GetMapping("/bookings/history")
    public String bookingHistory(Model model, Principal principal) {
        model.addAttribute("bookings", bookingService.findByUsername(principal.getName()));
        return "passenger/booking-history";
    }

    @PostMapping("/booking/cancel")
    public String cancelBooking(@RequestParam String pnr,
                                Principal principal,
                                RedirectAttributes redirectAttributes) {
        try {
            Cancellation cancellation = bookingService.cancel(pnr, principal.getName());
            redirectAttributes.addFlashAttribute("successMessage",
                    "Booking cancelled. Refund of ₹" + String.format("%.2f", cancellation.getRefundAmount()) + " will be processed.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/bookings/history";
    }
}
