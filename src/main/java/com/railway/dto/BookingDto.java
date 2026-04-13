package com.railway.dto;

import com.railway.model.Booking;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.util.List;

@Data
public class BookingDto {

    @NotNull(message = "Schedule is required")
    private Long scheduleId;

    @NotNull(message = "Seat class is required")
    private Booking.SeatClass seatClass;

    @NotBlank(message = "Contact email is required")
    @Email
    private String contactEmail;

    @NotBlank(message = "Contact phone is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone must be 10 digits")
    private String contactPhone;

    @NotEmpty(message = "At least one passenger is required")
    @Valid
    private List<PassengerDto> passengers;
}
