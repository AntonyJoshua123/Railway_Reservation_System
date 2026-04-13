package com.railway.controller;

import com.railway.dto.TrainDto;
import com.railway.model.*;
import com.railway.service.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final TrainService trainService;
    private final ScheduleService scheduleService;
    private final BookingService bookingService;
    private final UserService userService;
    private final StationService stationService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalTrains", trainService.findAllActive().size());
        model.addAttribute("totalBookings", bookingService.findAll().size());
        model.addAttribute("totalUsers", userService.findAll().size());
        return "admin/dashboard";
    }

    // --- Trains ---
    @GetMapping("/trains")
    public String listTrains(Model model) {
        model.addAttribute("trains", trainService.findAll());
        return "admin/trains";
    }

    @GetMapping("/trains/new")
    public String newTrainForm(Model model) {
        model.addAttribute("trainDto", new TrainDto());
        model.addAttribute("trainTypes", Train.TrainType.values());
        return "admin/train-form";
    }

    @GetMapping("/trains/edit/{id}")
    public String editTrainForm(@PathVariable Long id, Model model) {
        model.addAttribute("trainDto", trainService.toDto(trainService.findById(id)));
        model.addAttribute("trainTypes", Train.TrainType.values());
        return "admin/train-form";
    }

    @PostMapping("/trains/save")
    public String saveTrain(@Valid @ModelAttribute("trainDto") TrainDto dto,
                            BindingResult result,
                            RedirectAttributes redirectAttributes,
                            Model model) {
        if (result.hasErrors()) {
            model.addAttribute("trainTypes", Train.TrainType.values());
            return "admin/train-form";
        }
        try {
            trainService.save(dto);
            redirectAttributes.addFlashAttribute("successMessage", "Train saved successfully.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/admin/trains";
    }

    @PostMapping("/trains/delete/{id}")
    public String deleteTrain(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        trainService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Train deactivated.");
        return "redirect:/admin/trains";
    }

    // --- Schedules ---
    @GetMapping("/schedules")
    public String listSchedules(Model model) {
        model.addAttribute("schedules", scheduleService.findAll());
        return "admin/schedules";
    }

    @GetMapping("/schedules/new")
    public String newScheduleForm(Model model) {
        model.addAttribute("schedule", new Schedule());
        model.addAttribute("trains", trainService.findAllActive());
        model.addAttribute("stations", stationService.findAll());
        return "admin/schedule-form";
    }

    @PostMapping("/schedules/save")
    public String saveSchedule(@ModelAttribute Schedule schedule,
                               RedirectAttributes redirectAttributes) {
        // Populate available seats from train defaults
        Train train = trainService.findById(schedule.getTrain().getId());
        schedule.setTrain(train);
        if (schedule.getAvailableSleeper() == null) schedule.setAvailableSleeper(train.getTotalSeatsSleeper());
        if (schedule.getAvailable3AC() == null)     schedule.setAvailable3AC(train.getTotalSeats3AC());
        if (schedule.getAvailable2AC() == null)     schedule.setAvailable2AC(train.getTotalSeats2AC());
        if (schedule.getAvailable1AC() == null)     schedule.setAvailable1AC(train.getTotalSeats1AC());

        scheduleService.save(schedule);
        redirectAttributes.addFlashAttribute("successMessage", "Schedule saved.");
        return "redirect:/admin/schedules";
    }

    @PostMapping("/schedules/delete/{id}")
    public String deleteSchedule(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        scheduleService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Schedule deleted.");
        return "redirect:/admin/schedules";
    }

    // --- Bookings ---
    @GetMapping("/bookings")
    public String listBookings(Model model) {
        model.addAttribute("bookings", bookingService.findAll());
        return "admin/bookings";
    }

    // --- Users ---
    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("users", userService.findAll());
        return "admin/users";
    }
}
