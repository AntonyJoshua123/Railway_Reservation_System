package com.railway.dto;

import com.railway.model.Passenger;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class PassengerDto {

    @NotBlank(message = "Passenger name is required")
    @Size(max = 100)
    private String name;

    @NotNull(message = "Age is required")
    @Min(value = 1, message = "Age must be at least 1")
    @Max(value = 120, message = "Age must be at most 120")
    private Integer age;

    @NotNull(message = "Gender is required")
    private Passenger.Gender gender;

    private String idProofType;
    private String idProofNumber;
    private Passenger.BerthPreference berthPreference = Passenger.BerthPreference.NO_PREFERENCE;
}
