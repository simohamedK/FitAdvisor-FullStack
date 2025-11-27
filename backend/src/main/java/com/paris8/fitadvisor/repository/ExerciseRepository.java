package com.paris8.fitadvisor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.paris8.fitadvisor.model.Exercise;
import java.util.List;

public interface ExerciseRepository extends JpaRepository<Exercise, Integer> {
    
    
    List<Exercise> findByObjectifAndNiveau(String objectif, String niveau);
    List<Exercise> findByObjectifAndNiveauOrderByAverageRatingDesc(String objectif, String niveau);
    long countByObjectif(String objectif);
}