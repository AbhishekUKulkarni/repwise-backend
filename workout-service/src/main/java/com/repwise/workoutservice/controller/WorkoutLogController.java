package com.repwise.workoutservice.controller;
import com.repwise.workoutservice.dto.WorkoutLogRequest;
import com.repwise.workoutservice.dto.WorkoutLogResponse;
import com.repwise.workoutservice.service.WorkoutLogService;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/workouts")
public class WorkoutLogController {

    private final WorkoutLogService workoutLogService;

    public WorkoutLogController(WorkoutLogService workoutLogService) {
        this.workoutLogService = workoutLogService;
    }


    @PostMapping
    public ResponseEntity<WorkoutLogResponse> saveWorkout(
            @Valid @RequestBody WorkoutLogRequest request) {

        return ResponseEntity.ok(
                workoutLogService.saveWorkout(request));
    }



    @GetMapping("/me")
    public ResponseEntity<Page<WorkoutLogResponse>> getMyLogs(

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "workoutDate") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {

        return ResponseEntity.ok(
                workoutLogService.getMyLogs(
                        page, size, sortBy, direction));
    }


    @GetMapping("/date/{date}")
    public ResponseEntity<Page<WorkoutLogResponse>> getByDate(

            @PathVariable
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date,

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "workoutDate") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {

        return ResponseEntity.ok(
                workoutLogService.getByDate(
                        date, page, size, sortBy, direction));
    }



    @GetMapping("/range")
    public ResponseEntity<Page<WorkoutLogResponse>> getByDateRange(

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate start,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate end,

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "workoutDate") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {

        return ResponseEntity.ok(
                workoutLogService.getByDateRange(
                        start, end, page, size, sortBy, direction));
    }



    @PatchMapping("/{id}")
    public ResponseEntity<WorkoutLogResponse> updateWorkout(
            @PathVariable Long id,
            @Valid @RequestBody WorkoutLogRequest request) {

        return ResponseEntity.ok(
                workoutLogService.updateWorkout(id, request));
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteWorkout(
            @PathVariable Long id) {

        workoutLogService.deleteWorkout(id);

        return ResponseEntity.ok("Workout deleted successfully");
    }
}