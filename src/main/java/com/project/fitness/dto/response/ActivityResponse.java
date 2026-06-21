package com.project.fitness.dto.response;

import com.project.fitness.entity.Activity;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@Builder
public class ActivityResponse {

    private Long id;
    private String activityType;
    private Integer durationMinutes;
    private Integer caloriesBurned;
    private LocalDate date;

    public static ActivityResponse from(Activity activity) {
        return ActivityResponse.builder()
                .id(activity.getId())
                .activityType(activity.getActivityType())
                .durationMinutes(activity.getDurationMinutes())
                .caloriesBurned(activity.getCaloriesBurned())
                .date(activity.getDate())
                .build();
    }
}
