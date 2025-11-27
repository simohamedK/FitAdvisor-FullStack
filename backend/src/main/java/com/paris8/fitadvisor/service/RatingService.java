package com.paris8.fitadvisor.service; 

import com.paris8.fitadvisor.model.Exercise;
import com.paris8.fitadvisor.model.ExerciseRating;
import com.paris8.fitadvisor.repository.ExerciseRepository;
import com.paris8.fitadvisor.repository.ExerciseRatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class RatingService {

    @Autowired
    private ExerciseRatingRepository ratingRepository;

    @Autowired
    private ExerciseRepository exerciseRepository;

    @Transactional // Important : garantit que tout réussit ou échoue ensemble
    public void submitRating(Integer userId, Integer exerciseId, int rating) {
        
        // 1. Enregistrer ou Mettre à jour la note individuelle
        Optional<ExerciseRating> existingRatingOpt = ratingRepository.findByUserIdAndExerciseId(userId, exerciseId);
        
        ExerciseRating ratingEntry;
        if (existingRatingOpt.isPresent()) {
            ratingEntry = existingRatingOpt.get();
        } else {
            ratingEntry = new ExerciseRating();
            ratingEntry.setUserId(userId);
            ratingEntry.setExerciseId(exerciseId);
        }
        ratingEntry.setRating(rating);
        ratingRepository.save(ratingEntry);

        // 2. Recalculer la note moyenne pour l'exercice
        updateExerciseAverageRating(exerciseId);
    }

    private void updateExerciseAverageRating(Integer exerciseId) {
        // 1. Trouver toutes les notes pour cet exercice
        List<ExerciseRating> allRatings = ratingRepository.findAllByExerciseId(exerciseId);
        
        if (allRatings.isEmpty()) {
            return; // Ne devrait pas arriver, mais par sécurité
        }

        // 2. Calculer la moyenne
        double sum = 0;
        for (ExerciseRating r : allRatings) {
            sum += r.getRating();
        }
        float average = (float) (sum / allRatings.size());
        int totalRatings = allRatings.size();

        // 3. Mettre à jour l'entité Exercice
        Exercise exercise = exerciseRepository.findById(exerciseId)
                .orElseThrow(() -> new RuntimeException("Exercice non trouvé"));
        
        exercise.setAverageRating(average);
        exercise.setTotalRatings(totalRatings);
        exerciseRepository.save(exercise);
    }
}