package com.paris8.fitadvisor.controller; 

import com.paris8.fitadvisor.model.Exercise;
import com.paris8.fitadvisor.model.User;
import com.paris8.fitadvisor.repository.UserRepository;
import com.paris8.fitadvisor.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/recommendations")
@CrossOrigin(origins = "http://localhost:4200")
public class RecommendationController {

    @Autowired
    private RecommendationService recommendationService;

    @Autowired
    private UserRepository userRepository;

    // Helper pour trouver l'ID de l'utilisateur
    private Integer getCurrentUserId(Authentication authentication) {
        String userEmail = authentication.getName();
        User currentUser = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        return currentUser.getId();
    }

    /**
     * C'EST VOTRE ENDPOINT DE RECOMMANDATION MIS À JOUR (V2) 
     * * Il est appelé par le 'GET /api/recommendations' de votre frontend.
     */
    @GetMapping
    public ResponseEntity<List<Exercise>> getMyRecommendations(Authentication authentication) {
        
        // 1. Obtenir l'ID de l'utilisateur actuel
        Integer userId = getCurrentUserId(authentication);
        
        // 2. Tenter d'obtenir des recommandations V2 (Collaboratives)
        List<Exercise> recosV2 = recommendationService.getCollaborativeRecommendations(userId);
        
        // 3. Logique de repli (Fallback)
        // Si le filtrage V2 ne renvoie rien (ex: nouvel utilisateur sans "likes"),
        // on appelle la V1 (filtrage par profil) pour ne pas renvoyer une page vide.
        if (recosV2.isEmpty()) {
            List<Exercise> recosV1 = recommendationService.getRecommendationsForCurrentUser();
            return ResponseEntity.ok(recosV1);
        }

        // 4. Renvoyer les recommandations V2
        return ResponseEntity.ok(recosV2);
    }
}