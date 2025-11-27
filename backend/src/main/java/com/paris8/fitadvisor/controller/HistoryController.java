package com.paris8.fitadvisor.controller; 

import com.paris8.fitadvisor.model.Exercise;
import com.paris8.fitadvisor.model.User;
import com.paris8.fitadvisor.model.UserHistory;
import com.paris8.fitadvisor.model.dto.UserHistoryDTO;
import com.paris8.fitadvisor.repository.ExerciseRepository;
import com.paris8.fitadvisor.repository.UserHistoryRepository;
import com.paris8.fitadvisor.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication; // Pour trouver l'utilisateur
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/history")
@CrossOrigin(origins = "http://localhost:4200")
public class HistoryController {

    @Autowired
    private UserHistoryRepository historyRepository;

    @Autowired
    private UserRepository userRepository; // Pour trouver l'ID de l'utilisateur

    @Autowired
    private ExerciseRepository exerciseRepository;
    
    private Integer getCurrentUserId(Authentication authentication) {
        String userEmail = authentication.getName();
        User currentUser = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        return currentUser.getId();
    }
    
    // GET /api/history : Récupère l'historique de l'utilisateur connecté
    @GetMapping
    public ResponseEntity<List<UserHistoryDTO>> getMyHistory(Authentication authentication) {
        
        // 1. Trouver l'ID de l'utilisateur
        Integer currentUserId = getCurrentUserId(authentication);
        
        // 2. Récupérer son historique (Ex: [Historique(exerciseId=51), ...])
        List<UserHistory> historyList = historyRepository.findByUserIdOrderByDateDesc(currentUserId);
        
        // 3. Récupérer TOUS les exercices (Ex: [Exercice(id=51, name="Pompes"), ...])
        // Nous les mettons dans une Map pour une recherche ultra-rapide
        Map<Integer, Exercise> exerciseMap = exerciseRepository.findAll().stream()
                .collect(Collectors.toMap(Exercise::getId, Function.identity()));

        // 4. Combiner les deux listes
        List<UserHistoryDTO> historyDTOList = historyList.stream()
            .map(historyEntry -> {
                UserHistoryDTO dto = new UserHistoryDTO();
                
                // Remplir les infos de l'historique
                dto.setHistoryId(historyEntry.getId());
                dto.setDate(historyEntry.getDate());
                dto.setPerformance(historyEntry.getPerformance());
                dto.setFeedback(historyEntry.getFeedback());

                // Trouver l'exercice correspondant dans la Map
                Exercise exercise = exerciseMap.get(historyEntry.getExerciseId());
                
                // Remplir les infos de l'exercice
                if (exercise != null) {
                    dto.setExerciseName(exercise.getName());
                    dto.setExerciseImageUrl(exercise.getImageUrl());
                    dto.setExerciseObjectif(exercise.getObjectif());
                    dto.setExerciseNiveau(exercise.getNiveau());
                } else {
                    dto.setExerciseName("Exercice supprimé"); // Sécurité si l'exercice n'existe plus
                }
                
                return dto;
            })
            .collect(Collectors.toList());

        // 5. Renvoyer la liste DTO "lisible"
        return ResponseEntity.ok(historyDTOList);
    }

    // POST /api/history : Ajoute une entrée au journal [cite: 1338]
    @PostMapping
    public ResponseEntity<UserHistory> addHistoryEntry(@RequestBody Map<String, String> payload, Authentication authentication) {
        
        // 1. Trouver l'utilisateur actuel
        String userEmail = authentication.getName();
        User currentUser = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // 2. Créer la nouvelle entrée d'historique
        UserHistory newEntry = new UserHistory();
        newEntry.setUserId(currentUser.getId());
        newEntry.setExerciseId(Integer.parseInt(payload.get("exerciseId")));
        newEntry.setPerformance(payload.get("performance"));
        newEntry.setFeedback(payload.get("feedback"));
        newEntry.setDate(LocalDate.now()); // Met la date d'aujourd'hui

        // 3. Sauvegarder
        UserHistory savedEntry = historyRepository.save(newEntry);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntry);
    }
}