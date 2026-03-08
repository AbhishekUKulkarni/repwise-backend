package com.repwise.workoutservice.repository;

import java.time.LocalDate;
import java.util.Optional;

import com.repwise.workoutservice.entity.WorkoutLog;
import com.repwise.workoutservice.enums.WorkoutType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkoutLogRepository
        extends JpaRepository<WorkoutLog, Long> {

    Optional<WorkoutLog> findByIdAndUsername(
            Long id,
            String username);

    Page<WorkoutLog> findByUsername(
            String username,
            Pageable pageable);

    Page<WorkoutLog> findByUsernameAndWorkoutDate(
            String username,
            LocalDate workoutDate,
            Pageable pageable);

    Page<WorkoutLog> findByUsernameAndWorkoutDateBetween(
            String username,
            LocalDate start,
            LocalDate end,
            Pageable pageable);
    Optional<WorkoutLog> findTopByUsernameAndWorkoutOrderByWeightDesc(
            String username,
            WorkoutType workout);
}