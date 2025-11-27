package com.paris8.fitadvisor.controller;  

import com.paris8.fitadvisor.model.Exercise;
import com.paris8.fitadvisor.model.User;
import com.paris8.fitadvisor.model.UserLike;
import com.paris8.fitadvisor.repository.ExerciseRepository;
import com.paris8.fitadvisor.repository.UserLikeRepository;
import com.paris8.fitadvisor.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;
import java.util.List;
import java.util.Set; // Pour renvoyer un ensemble d'IDs

@RestController
@RequestMapping("/api/likes")
@CrossOrigin(origins = "http://localhost:4200")
public class LikeController {

    @Autowired
    private UserLikeRepository userLikeRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ExerciseRepository exerciseRepository;
    
    // Helper pour trouver l'ID de l'utilisateur
    private Integer getCurrentUserId(Authentication authentication) {
        String userEmail = authentication.getName();
        User currentUser = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        return currentUser.getId();
    }

    // GET /api/likes/my-likes : Renvoie la LISTE des IDs des exercices que j'aime
    @GetMapping("/my-likes")
    public ResponseEntity<Set<Integer>> getMyLikes(Authentication authentication) {
        Integer userId = getCurrentUserId(authentication);
        
        Set<Integer> likedExerciseIds = userLikeRepository.findByUserId(userId)
            .stream()
            .map(UserLike::getExerciseId)
            .collect(Collectors.toSet());
            
        return ResponseEntity.ok(likedExerciseIds);
    }

    // POST /api/likes/{exerciseId} : "Aimer" un exercice
    @PostMapping("/{exerciseId}")
    public ResponseEntity<UserLike> likeExercise(@PathVariable Integer exerciseId, Authentication authentication) {
        Integer userId = getCurrentUserId(authentication);

        // Vérifier si le "like" existe déjà
        if (userLikeRepository.findByUserIdAndExerciseId(userId, exerciseId).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build(); // 409 Conflit
        }

        UserLike newUserLike = new UserLike(userId, exerciseId);
        UserLike savedLike = userLikeRepository.save(newUserLike);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedLike);
    }

    // DELETE /api/likes/{exerciseId} : "Ne plus aimer" un exercice
    @DeleteMapping("/{exerciseId}")
    public ResponseEntity<Void> unlikeExercise(@PathVariable Integer exerciseId, Authentication authentication) {
        Integer userId = getCurrentUserId(authentication);

        userLikeRepository.deleteByUserIdAndExerciseId(userId, exerciseId);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/my-liked-exercises")
    public ResponseEntity<List<Exercise>> getMyLikedExercises(Authentication authentication) {
        Integer userId = getCurrentUserId(authentication);
        
        // 1. Obtenir les objets "UserLike" (qui contiennent les exerciseId)
        List<UserLike> userLikes = userLikeRepository.findByUserId(userId);
        
        // 2. Extraire juste les IDs
        List<Integer> exerciseIds = userLikes.stream()
                                            .map(UserLike::getExerciseId)
                                            .collect(Collectors.toList());
        
        // 3. Utiliser les IDs pour trouver les exercices complets
        List<Exercise> likedExercises = exerciseRepository.findAllById(exerciseIds);
        
        return ResponseEntity.ok(likedExercises);
    }
}