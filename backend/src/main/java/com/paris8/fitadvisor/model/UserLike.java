package com.paris8.fitadvisor.model;

import jakarta.persistence.*;

@Entity
@Table(name = "USER_LIKES", uniqueConstraints = {
    // Empêche un utilisateur d'aimer le même exercice deux fois
    @UniqueConstraint(columnNames = {"user_id", "exercise_id"})
})
public class UserLike {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "user_id", nullable = false)
    private Integer userId;

    @Column(name = "exercise_id", nullable = false)
    private Integer exerciseId;

    // Constructeur vide requis par JPA
    public UserLike() {}

    // Constructeur pratique
    public UserLike(Integer userId, Integer exerciseId) {
        this.userId = userId;
        this.exerciseId = exerciseId;
    }

    // Getters et Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public Integer getExerciseId() { return exerciseId; }
    public void setExerciseId(Integer exerciseId) { this.exerciseId = exerciseId; }
}