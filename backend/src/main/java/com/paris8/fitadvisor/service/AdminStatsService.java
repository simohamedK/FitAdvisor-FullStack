package com.paris8.fitadvisor.service; 

import com.paris8.fitadvisor.repository.ExerciseRepository;
import com.paris8.fitadvisor.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AdminStatsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ExerciseRepository exerciseRepository;

    public Map<String, Long> getDashboardStats() {
        Map<String, Long> stats = new HashMap<>();

        // Statistiques Utilisateurs
        long totalUsers = userRepository.count();
        stats.put("totalUsers", totalUsers);
        stats.put("totalAdmins", userRepository.countByRole("ADMIN"));
        stats.put("totalNormalUsers", userRepository.countByRole("USER"));

        // Statistiques Exercices
        long totalExercises = exerciseRepository.count();
        stats.put("totalExercises", totalExercises);
        
        stats.put("totalPriseDeMasse", exerciseRepository.countByObjectif("prise de masse"));
        stats.put("totalPerteDePoids", exerciseRepository.countByObjectif("perte de poids"));
        stats.put("totalDebutants", userRepository.countByNiveau("débutant"));
        return stats;
    }
}