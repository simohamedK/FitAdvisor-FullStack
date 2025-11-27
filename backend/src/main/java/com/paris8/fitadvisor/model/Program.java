// Fichier : src/main/java/com/paris8/fitadvisor/model/Program.java
package com.paris8.fitadvisor.model; // ⚠️ Vérifiez votre package

import jakarta.persistence.*;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "PROGRAMS")
public class Program {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private String level; // 'débutant', 'intermédiaire', 'avancé'

    // Relation : Un programme contient plusieurs "workouts" (exercices)
    @OneToMany(mappedBy = "program", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JsonManagedReference // Gère la sérialisation (partie 1)
    private List<ProgramWorkout> workouts;
    
    // Constructeur vide pour JPA
    public Program() {}

    // Getters et Setters pour tous les champs
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    public List<ProgramWorkout> getWorkouts() { return workouts; }
    public void setWorkouts(List<ProgramWorkout> workouts) { this.workouts = workouts; }
}