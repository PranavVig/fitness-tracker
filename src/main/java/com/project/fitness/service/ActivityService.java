package com.project.fitness.service;

import com.project.fitness.dto.request.ActivityRequest;
import com.project.fitness.dto.response.ActivityResponse;
import com.project.fitness.entity.Activity;
import com.project.fitness.entity.User;
import com.project.fitness.exception.ResourceNotFoundException;
import com.project.fitness.repository.ActivityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ActivityService {

    private final ActivityRepository activityRepository;
    private final UserService userService;

    public ActivityResponse createActivity(String email, ActivityRequest request) {
        User user = userService.findUserByEmail(email);

        Activity activity = Activity.builder()
                .activityType(request.getActivityType())
                .durationMinutes(request.getDurationMinutes())
                .caloriesBurned(request.getCaloriesBurned())
                .date(request.getDate())
                .user(user)
                .build();

        activityRepository.save(activity);
        return ActivityResponse.from(activity);
    }

    public ActivityResponse updateActivity(String email, Long activityId, ActivityRequest request) {
        Activity activity = findActivityForUser(email, activityId);

        activity.setActivityType(request.getActivityType());
        activity.setDurationMinutes(request.getDurationMinutes());
        activity.setCaloriesBurned(request.getCaloriesBurned());
        activity.setDate(request.getDate());

        activityRepository.save(activity);
        return ActivityResponse.from(activity);
    }

    public void deleteActivity(String email, Long activityId) {
        Activity activity = findActivityForUser(email, activityId);
        activityRepository.delete(activity);
    }

    public List<ActivityResponse> getActivitiesByUser(String email) {
        User user = userService.findUserByEmail(email);

        return activityRepository.findByUserIdOrderByDateDesc(user.getId())
                .stream()
                .map(ActivityResponse::from)
                .toList();
    }

    private Activity findActivityForUser(String email, Long activityId) {
        User user = userService.findUserByEmail(email);

        Activity activity = activityRepository.findById(activityId)
                .orElseThrow(() -> new ResourceNotFoundException("Activity not found"));

        if (!activity.getUser().getId().equals(user.getId())) {
            throw new ResourceNotFoundException("Activity not found");
        }

        return activity;
    }
}
