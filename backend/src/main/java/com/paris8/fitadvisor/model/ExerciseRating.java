package com.paris8.fitadvisor.model; 

import jakarta.persistence.*;

@Entity
@Table(name = "EXERCISE_RATINGS", uniqueConstraints = {
    // Un utilisateur ne peut noter un exercice qu'UNE SEULE fois
    @UniqueConstraint(columnNames = {"user_id", "exercise_id"})
})
public class ExerciseRating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "user_id", nullable = false)
    private Integer userId;

    @Column(name = "exercise_id", nullable = false)
    private Integer exerciseId;

    @Column(nullable = false)
    private int rating; // La note (ex: 1, 2, 3, 4, ou 5)

    public ExerciseRating() {}

    // Getters et Setters...
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public Integer getExerciseId() { return exerciseId; }
    public void setExerciseId(Integer exerciseId) { this.exerciseId = exerciseId; }
    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
}