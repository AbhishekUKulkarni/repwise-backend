package com.repwise.workoutservice.service;

import com.repwise.workoutservice.dto.WorkoutLogRequest;
import com.repwise.workoutservice.dto.WorkoutLogResponse;
import java.time.LocalDate;

import org.springframework.data.domain.Page;

public interface WorkoutLogService {

    WorkoutLogResponse saveWorkout(WorkoutLogRequest request);

    WorkoutLogResponse updateWorkout(Long id, WorkoutLogRequest request);

    void deleteWorkout(Long id);

    Page<WorkoutLogResponse> getMyLogs(
            int page,
            int size,
            String sortBy,
            String direction);

    Page<WorkoutLogResponse> getByDate(
            LocalDate date,
            int page,
            int size,
            String sortBy,
            String direction);

    Page<WorkoutLogResponse> getByDateRange(
            LocalDate start,
            LocalDate end,
            int page,
            int size,
            String sortBy,
            String direction);



}