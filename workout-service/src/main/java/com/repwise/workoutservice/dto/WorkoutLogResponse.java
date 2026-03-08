package com.repwise.workoutservice.dto;


import com.repwise.workoutservice.enums.MuscleGroup;
import com.repwise.workoutservice.enums.WorkoutType;

import java.time.LocalDate;

public record WorkoutLogResponse(

        Long id,
        MuscleGroup muscle,
        WorkoutType workout,
        Integer reps,
        Integer sets,
        Double weight,
        LocalDate workoutDate
) {}