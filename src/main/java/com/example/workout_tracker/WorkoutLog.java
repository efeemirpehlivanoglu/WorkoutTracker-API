package com.example.workout_tracker;

import java.util.UUID;

public class WorkoutLog {
    private String id;
    private String exerciseName; // Örn: Bench Press, Squat
    private double weight;       // Ağırlık (kg)
    private int sets;           // Set sayısı
    private int reps;           // Tekrar sayısı

    public WorkoutLog(String exerciseName, double weight, int sets, int reps) {
        this.id = UUID.randomUUID().toString(); // Eşsiz ID
        this.exerciseName = exerciseName;
        this.weight = weight;
        this.sets = sets;
        this.reps = reps;
    }

    // Spring Boot'un veriyi JSON'a dönüştürebilmesi için Getter metotları şarttır
    public String getId() { return id; }
    public String getExerciseName() { return exerciseName; }
    public double getWeight() { return weight; }
    public int getSets() { return sets; }
    public int getReps() { return reps; }
}