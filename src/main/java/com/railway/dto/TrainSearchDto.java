package com.railway.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

@Data
public class TrainSearchDto {

    @NotBlank(message = "Source station is required")
    private String sourceCode;

    @NotBlank(message = "Destination station is required")
    private String destinationCode;

    @NotNull(message = "Travel date is required")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate travelDate;
}
