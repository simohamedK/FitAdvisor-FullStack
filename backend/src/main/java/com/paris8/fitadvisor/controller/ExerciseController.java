package com.paris8.fitadvisor.controller;

//... imports ...
import com.paris8.fitadvisor.model.Exercise;
import com.paris8.fitadvisor.repository.ExerciseRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/exercises")
@CrossOrigin(origins = "http://localhost:4200")
public class ExerciseController {

 @Autowired
 private ExerciseRepository exerciseRepository;

 // TOUT LE MONDE peut voir la liste
 @GetMapping
 public List<Exercise> getAllExercises() {
     return exerciseRepository.findAll();
 }
 
 // TOUT LE MONDE peut voir un exercice
 @GetMapping("/{id}")
 public ResponseEntity<Exercise> getExerciseById(@PathVariable Integer id) {
     return exerciseRepository.findById(id)
             .map(ResponseEntity::ok)
             .orElse(ResponseEntity.notFound().build());
 }

 // SEUL UN ADMIN peut créer [cite: 105]
 @PostMapping
 @PreAuthorize("hasAuthority('ADMIN')") // Nécessite la sécurité
 public ResponseEntity<Exercise> createExercise(@RequestBody Exercise exercise) {
     Exercise savedExercise = exerciseRepository.save(exercise);
     return ResponseEntity.status(HttpStatus.CREATED).body(savedExercise);
 }

 // SEUL UN ADMIN peut modifier
 @PutMapping("/{id}")
 @PreAuthorize("hasAuthority('ADMIN')")
 public ResponseEntity<Exercise> updateExercise(@PathVariable Integer id, @RequestBody Exercise exerciseDetails) {
     return exerciseRepository.findById(id)
             .map(exercise -> {
                 exercise.setName(exerciseDetails.getName());
                 exercise.setObjectif(exerciseDetails.getObjectif());
                 exercise.setNiveau(exerciseDetails.getNiveau());
                 exercise.setMuscle(exerciseDetails.getMuscle());
                 exercise.setDescription(exerciseDetails.getDescription());
                 exercise.setImageUrl(exerciseDetails.getImageUrl());
                 return ResponseEntity.ok(exerciseRepository.save(exercise));
             })
             .orElse(ResponseEntity.notFound().build());
 }

 // SEUL UN ADMIN peut supprimer
 @DeleteMapping("/{id}")
 @PreAuthorize("hasAuthority('ADMIN')")
 public ResponseEntity<Void> deleteExercise(@PathVariable Integer id) {
     return exerciseRepository.findById(id)
             .map(exercise -> {
                 exerciseRepository.delete(exercise);
                 return ResponseEntity.ok().<Void>build();
             })
             .orElse(ResponseEntity.notFound().build());
 }
}