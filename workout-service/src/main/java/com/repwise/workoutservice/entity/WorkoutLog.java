package com.repwise.workoutservice.entity;


import com.repwise.workoutservice.enums.MuscleGroup;
import com.repwise.workoutservice.enums.WorkoutType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class WorkoutLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;   // auto generated PK


    private String username; // from JWT

    @Enumerated(EnumType.STRING)
    private MuscleGroup muscle;

    @Enumerated(EnumType.STRING)
    private WorkoutType workout;

    private Integer reps;
    private Integer sets;
    private Double weight;
    private LocalDate workoutDate;
    private Boolean personalRecord = false;
}