package com.paris8.fitadvisor.controller;  

import com.paris8.fitadvisor.model.ExerciseRating;
import com.paris8.fitadvisor.repository.UserRepository;
import com.paris8.fitadvisor.repository.ExerciseRatingRepository;
import com.paris8.fitadvisor.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/ratings")
@CrossOrigin(origins = "http://localhost:4200")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ExerciseRatingRepository ratingRepository;

    // Helper pour trouver l'ID de l'utilisateur
    private Integer getCurrentUserId(Authentication authentication) {
        return userRepository.findByEmail(authentication.getName()).get().getId();
    }

    // POST /api/ratings : L'utilisateur soumet une note
    @PostMapping
    public ResponseEntity<Void> submitRating(@RequestBody Map<String, Object> payload, Authentication authentication) {
        Integer userId = getCurrentUserId(authentication);
        Integer exerciseId = (Integer) payload.get("exerciseId");
        Integer rating = (Integer) payload.get("rating");

        if (rating < 1 || rating > 5) {
            return ResponseEntity.badRequest().build(); // Mauvaise requête
        }

        ratingService.submitRating(userId, exerciseId, rating);
        return ResponseEntity.ok().build();
    }

    // GET /api/ratings/my-ratings : Renvoie les notes de l'utilisateur
    @GetMapping("/my-ratings")
    public ResponseEntity<Map<Integer, Integer>> getMyRatings(Authentication authentication) {
        Integer userId = getCurrentUserId(authentication);
        
        // Renvoie une Map<exerciseId, rating> ex: { 51: 5, 53: 4 }
        Map<Integer, Integer> myRatingsMap = ratingRepository.findAllByUserId(userId)
            .stream()
            .collect(Collectors.toMap(ExerciseRating::getExerciseId, ExerciseRating::getRating));
            
        return ResponseEntity.ok(myRatingsMap);
    }
}