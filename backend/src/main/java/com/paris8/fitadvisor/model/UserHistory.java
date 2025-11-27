package com.paris8.fitadvisor.model;  

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "USER_HISTORY")
public class UserHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "user_id") // Correspond au MCD
    private Integer userId;

    @Column(name = "exercise_id") // Correspond au MCD
    private Integer exerciseId;

    private LocalDate date; // Correspond au MCD [cite: 1278]

    private String performance; // Correspond au MCD [cite: 1279]
    private String feedback; // Correspond au MCD [cite: 1282]

    // Nécessaire pour Hibernate/JPA
    public UserHistory() {
    }

   

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public Integer getExerciseId() { return exerciseId; }
    public void setExerciseId(Integer exerciseId) { this.exerciseId = exerciseId; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getPerformance() { return performance; }
    public void setPerformance(String performance) { this.performance = performance; }
    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }
}