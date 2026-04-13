package com.railway.dto;

import com.railway.model.Train;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class TrainDto {

    private Long id;

    @NotBlank(message = "Train number is required")
    @Size(max = 10)
    private String trainNumber;

    @NotBlank(message = "Train name is required")
    @Size(max = 100)
    private String trainName;

    private Train.TrainType trainType;

    @NotNull @Min(0) private Integer totalSeatsSleeper;
    @NotNull @Min(0) private Integer totalSeats3AC;
    @NotNull @Min(0) private Integer totalSeats2AC;
    @NotNull @Min(0) private Integer totalSeats1AC;

    @NotNull @DecimalMin("0.0") private Double fareSleeper;
    @NotNull @DecimalMin("0.0") private Double fare3AC;
    @NotNull @DecimalMin("0.0") private Double fare2AC;
    @NotNull @DecimalMin("0.0") private Double fare1AC;

    private boolean active = true;
}
