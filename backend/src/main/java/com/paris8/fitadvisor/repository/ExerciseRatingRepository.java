package com.paris8.fitadvisor.repository;  

import com.paris8.fitadvisor.model.ExerciseRating;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ExerciseRatingRepository extends JpaRepository<ExerciseRating, Integer> {
    
    // Trouver une note spécifique
    Optional<ExerciseRating> findByUserIdAndExerciseId(Integer userId, Integer exerciseId);
    
    // Trouver toutes les notes pour un exercice (pour calculer la moyenne)
    List<ExerciseRating> findAllByExerciseId(Integer exerciseId);

    // Trouver toutes les notes d'un utilisateur (pour le frontend)
    List<ExerciseRating> findAllByUserId(Integer userId);
}