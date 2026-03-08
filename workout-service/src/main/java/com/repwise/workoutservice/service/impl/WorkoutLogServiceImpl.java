package com.repwise.workoutservice.service.impl;

import java.time.LocalDate;


import com.repwise.workoutservice.dto.WorkoutLogRequest;
import com.repwise.workoutservice.dto.WorkoutLogResponse;
import com.repwise.workoutservice.enums.WorkoutType;
import com.repwise.workoutservice.repository.WorkoutLogRepository;
import com.repwise.workoutservice.service.WorkoutLogService;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import com.repwise.workoutservice.entity.WorkoutLog;

@Service
public class WorkoutLogServiceImpl implements WorkoutLogService {

    private final WorkoutLogRepository repository;
    public WorkoutLogServiceImpl(WorkoutLogRepository repository) {
        this.repository = repository;

    }


    private String getCurrentUsername() {
        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();
        return auth.getName();
    }

    private WorkoutLogResponse mapToResponse(WorkoutLog log) {
        return new WorkoutLogResponse(
                log.getId(),
                log.getMuscle(),
                log.getWorkout(),
                log.getReps(),
                log.getSets(),
                log.getWeight(),
                log.getWorkoutDate()
        );
    }

    private Pageable buildPageable(
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        return PageRequest.of(page, size, sort);
    }


    @Override
    public WorkoutLogResponse saveWorkout(WorkoutLogRequest request) {

        String username = getCurrentUsername();
        WorkoutLog log = new WorkoutLog();
        log.setUsername(username);
        log.setMuscle(request.muscle());
        log.setWorkout(request.workout());
        log.setReps(request.reps());
        log.setSets(request.sets());
        log.setWeight(request.weight());

        log.setWorkoutDate(
                request.workoutDate() != null
                        ? request.workoutDate()
                        : LocalDate.now()
        );

        boolean isPR = false;

        if (isPRWorkout(request.workout()) && request.weight() != null) {

            var topLift =
                    repository.findTopByUsernameAndWorkoutOrderByWeightDesc(
                            username,
                            request.workout());

            if (topLift.isEmpty()
                    || request.weight() > topLift.get().getWeight()) {

                isPR = true;
            }
        }

        log.setPersonalRecord(isPR);

        // 🔹 Save first
        WorkoutLog saved = repository.save(log);

        // 🔹 Publish event AFTER save
        /*
         * if (isPR) {
         *
         * PRDetectedEvent event = PRDetectedEvent.builder() .userId(saved.getId()) //
         * better to use actual userId if you have it .username(username)
         * .workoutType(saved.getWorkout().name()) .weight(saved.getWeight())
         * .workoutDate(saved.getWorkoutDate()) .build();
         *
         * prKafkaProducer.publish(event); }
         */

        return mapToResponse(saved);
    }

    @Override
    public Page<WorkoutLogResponse> getMyLogs(
            int page,
            int size,
            String sortBy,
            String direction) {

        String username = getCurrentUsername();

        Pageable pageable =
                buildPageable(page, size, sortBy, direction);

        return repository
                .findByUsername(username, pageable)
                .map(this::mapToResponse);
    }



    @Override
    public Page<WorkoutLogResponse> getByDate(
            LocalDate date,
            int page,
            int size,
            String sortBy,
            String direction) {

        String username = getCurrentUsername();

        Pageable pageable =
                buildPageable(page, size, sortBy, direction);

        return repository
                .findByUsernameAndWorkoutDate(
                        username,
                        date,
                        pageable)
                .map(this::mapToResponse);
    }


    @Override
    public Page<WorkoutLogResponse> getByDateRange(
            LocalDate start,
            LocalDate end,
            int page,
            int size,
            String sortBy,
            String direction) {

        if (start.isAfter(end)) {
            throw new RuntimeException("Start date cannot be after end date");
        }

        String username = getCurrentUsername();

        Pageable pageable =
                buildPageable(page, size, sortBy, direction);

        return repository
                .findByUsernameAndWorkoutDateBetween(
                        username,
                        start,
                        end,
                        pageable)
                .map(this::mapToResponse);
    }

    private boolean isPRWorkout(@NotNull WorkoutType workout) {
        return workout == WorkoutType.SQUAT
                || workout == WorkoutType.FLAT_BENCH_PRESS
                || workout == WorkoutType.DEADLIFT;
    }

    @Override
    public WorkoutLogResponse updateWorkout(Long id, WorkoutLogRequest req) {

        String username = getCurrentUsername();

        WorkoutLog log = repository
                .findByIdAndUsername(id, username)
                .orElseThrow(() -> new RuntimeException("Workout not found"));

        if (req.muscle() != null)
            log.setMuscle(req.muscle());

        if (req.workout() != null)
            log.setWorkout(req.workout());

        if (req.reps() != null)
            log.setReps(req.reps());

        if (req.sets() != null)
            log.setSets(req.sets());

        if (req.weight() != null)
            log.setWeight(req.weight());

        if (req.workoutDate() != null)
            log.setWorkoutDate(req.workoutDate());

        return mapToResponse(repository.save(log));
    }


    @Override
    public void deleteWorkout(Long id) {

        String username = getCurrentUsername();

        WorkoutLog log = repository
                .findByIdAndUsername(id, username)
                .orElseThrow(() -> new RuntimeException("Workout not found"));

        repository.delete(log);
    }
}