package com.example.workout_tracker;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/workouts")
public class WorkoutController {

    // Antrenman kayıtlarını RAM'de tutacak hızlı listemiz
    private List<WorkoutLog> workoutList = new ArrayList<>();

    // 1. Yeni Antrenman Seti Ekle (POST)
    @PostMapping("/add")
    public String addWorkout(
            @RequestParam String exercise,
            @RequestParam double weight,
            @RequestParam int sets,
            @RequestParam int reps) {
        
        WorkoutLog newLog = new WorkoutLog(exercise, weight, sets, reps);
        workoutList.add(newLog);
        return "Egzersiz başarıyla kaydedildi: " + exercise + " (" + sets + "x" + reps + " - " + weight + "kg) 💪";
    }

    // 2. Yapılan Tüm Antrenmanları Listele (GET)
    @GetMapping("/history")
    public List<WorkoutLog> getWorkoutHistory() {
        return workoutList;
    }
}