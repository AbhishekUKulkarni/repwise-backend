package com.repwise.workoutservice.dto;


import com.repwise.workoutservice.enums.MuscleGroup;
import com.repwise.workoutservice.enums.WorkoutType;
import jakarta.validation.constraints.*;

import java.time.LocalDate;


public record WorkoutLogRequest(

        @NotNull
        MuscleGroup muscle,

        @NotNull
        WorkoutType workout,

        @Min(1)
        Integer reps,

        @Min(1)
        Integer sets,

        @Positive
        Double weight,

        LocalDate workoutDate
) {}