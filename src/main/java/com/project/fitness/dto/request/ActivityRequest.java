package com.project.fitness.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ActivityRequest {

    @NotBlank(message = "Activity type is required")
    private String activityType;

    @NotNull(message = "Duration is required")
    @Positive(message = "Duration must be positive")
    private Integer durationMinutes;

    @NotNull(message = "Calories burned is required")
    @Positive(message = "Calories must be positive")
    private Integer caloriesBurned;

    @NotNull(message = "Date is required")
    private LocalDate date;
}
