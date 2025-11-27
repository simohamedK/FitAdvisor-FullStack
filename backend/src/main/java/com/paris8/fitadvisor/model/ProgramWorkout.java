package com.paris8.fitadvisor.model; 

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "PROGRAM_WORKOUTS")
public class ProgramWorkout {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Relation : Appartient à un programme
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "program_id", nullable = false)
    @JsonBackReference
    private Program program;

    // Relation : Pointe vers un exercice
    @ManyToOne
    @JoinColumn(name = "exercise_id", nullable = false)
    private Exercise exercise; // Relation directe avec l'entité Exercise

    @Column(nullable = false)
    private Integer dayNumber; // Ex: 1 pour Lundi, 2 pour Mardi...

    @Column(nullable = false)
    private String sets; // Ex: "3" ou "4"

    @Column(nullable = false)
    private String reps; // Ex: "10-12" ou "8"

    // Constructeur vide pour JPA
    public ProgramWorkout() {}

    // Getters et Setters pour tous les champs
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Program getProgram() { return program; }
    public void setProgram(Program program) { this.program = program; }
    public Exercise getExercise() { return exercise; }
    public void setExercise(Exercise exercise) { this.exercise = exercise; }
    public Integer getDayNumber() { return dayNumber; }
    public void setDayNumber(Integer dayNumber) { this.dayNumber = dayNumber; }
    public String getSets() { return sets; }
    public void setSets(String sets) { this.sets = sets; }
    public String getReps() { return reps; }
    public void setReps(String reps) { this.reps = reps; }
}