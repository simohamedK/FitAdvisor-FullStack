package com.paris8.fitadvisor.controller;

import com.paris8.fitadvisor.model.*;
import com.paris8.fitadvisor.model.dto.ProgramDTO;
import com.paris8.fitadvisor.model.dto.ProgramWorkoutDTO;
import com.paris8.fitadvisor.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/programs")
@CrossOrigin(origins = "http://localhost:4200")
@PreAuthorize("hasAuthority('ADMIN')") // Sécurise tout le contrôleur
public class AdminProgramController {

    @Autowired private ProgramRepository programRepository;
    @Autowired private ProgramWorkoutRepository programWorkoutRepository;
    @Autowired private ExerciseRepository exerciseRepository; // Pour trouver l'exercice

    // --- Gestion des Programmes ---

    @PostMapping
    public ResponseEntity<Program> createProgram(@RequestBody ProgramDTO programDTO) {
        Program newProgram = new Program();
        newProgram.setName(programDTO.getName());
        newProgram.setDescription(programDTO.getDescription());
        newProgram.setLevel(programDTO.getLevel());
        Program savedProgram = programRepository.save(newProgram);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProgram);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Program> updateProgram(@PathVariable Integer id, @RequestBody ProgramDTO programDTO) {
        return programRepository.findById(id).map(program -> {
            program.setName(programDTO.getName());
            program.setDescription(programDTO.getDescription());
            program.setLevel(programDTO.getLevel());
            return ResponseEntity.ok(programRepository.save(program));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProgram(@PathVariable Integer id) {
        programRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    // --- Gestion des Exercices DANS un Programme ---

    @PostMapping("/{programId}/workouts")
    public ResponseEntity<ProgramWorkout> addWorkoutToProgram(
            @PathVariable Integer programId, 
            @RequestBody ProgramWorkoutDTO workoutDTO) {

        // 1. Trouver le programme parent
        Program program = programRepository.findById(programId)
                .orElseThrow(() -> new RuntimeException("Programme non trouvé"));
        
        // 2. Trouver l'exercice à lier
        Exercise exercise = exerciseRepository.findById(workoutDTO.getExerciseId())
                .orElseThrow(() -> new RuntimeException("Exercice non trouvé"));

        // 3. Créer le nouvel objet "workout"
        ProgramWorkout newWorkout = new ProgramWorkout();
        newWorkout.setProgram(program);
        newWorkout.setExercise(exercise);
        newWorkout.setDayNumber(workoutDTO.getDayNumber());
        newWorkout.setSets(workoutDTO.getSets());
        newWorkout.setReps(workoutDTO.getReps());

        ProgramWorkout savedWorkout = programWorkoutRepository.save(newWorkout);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedWorkout);
    }

    @DeleteMapping("/workouts/{workoutId}")
    public ResponseEntity<Void> removeWorkoutFromProgram(@PathVariable Integer workoutId) {
        // La sécurité est simple : si vous êtes admin, vous pouvez supprimer
        programWorkoutRepository.deleteById(workoutId);
        return ResponseEntity.ok().build();
    }
}