package com.paris8.fitadvisor.service;

import com.paris8.fitadvisor.model.Exercise;
import com.paris8.fitadvisor.model.User;
import com.paris8.fitadvisor.model.UserLike;
import com.paris8.fitadvisor.model.UserHistory;
import com.paris8.fitadvisor.repository.ExerciseRepository;
import com.paris8.fitadvisor.repository.UserHistoryRepository;
import com.paris8.fitadvisor.repository.UserLikeRepository;
import com.paris8.fitadvisor.repository.UserRepository;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.HashSet;

@Service
public class RecommendationService {

    @Autowired
    private ExerciseRepository exerciseRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserHistoryRepository historyRepository;
    @Autowired
    private UserLikeRepository userLikeRepository;
    
    
    public List<Exercise> getRecommendationsForCurrentUser() {
        // 1. Récupérer l'utilisateur connecté
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // 2. Récupérer les exercices qui correspondent au PROFIL (votre algo de base)
        List<Exercise> profileMatches = exerciseRepository.findByObjectifAndNiveauOrderByAverageRatingDesc(
            user.getObjectif(), 
            user.getNiveau()
        );

        // 3.L'INNOVATION : Utiliser l'historique
        // Récupérer les 10 derniers exercices faits par l'utilisateur
        List<UserHistory> recentHistory = historyRepository.findByUserIdOrderByDateDesc(user.getId());
        
        // Extraire les IDs des exercices faits récemment (ex: les 5 derniers)
        Set<Integer> recentExerciseIds = recentHistory.stream()
            .limit(5) // On ne veut pas sur-filtrer
            .map(UserHistory::getExerciseId)
            .collect(Collectors.toSet());

        // 4. Filtrer la liste de recommandations
        // On ne garde que les exercices qui correspondent au profil ET
        // qui ne sont PAS dans la liste des exercices récents.
        List<Exercise> finalRecommendations = profileMatches.stream()
            .filter(exercise -> !recentExerciseIds.contains(exercise.getId()))
            .collect(Collectors.toList());

        // S'il n'y a plus de recommandations (il a tout fait), 
        // on renvoie la liste originale pour qu'il ait quelque chose à faire.
        if (finalRecommendations.isEmpty()) {
            return profileMatches;
        }

        return finalRecommendations;
    }
    
public List<Exercise> getCollaborativeRecommendations(Integer currentUserId) {
        
        // 1. Obtenir les "likes" de l'utilisateur actuel
        Set<Integer> currentUserLikes = userLikeRepository.findByUserId(currentUserId)
                .stream()
                .map(UserLike::getExerciseId)
                .collect(Collectors.toSet());

        // 2. Trouver des utilisateurs "similaires"
        // On récupère TOUS les "likes" de la base
        List<UserLike> allLikes = userLikeRepository.findAll();
        
        // Regrouper les "likes" par utilisateur
        Map<Integer, Set<Integer>> userLikesMap = allLikes.stream()
            .collect(Collectors.groupingBy(
                UserLike::getUserId,
                Collectors.mapping(UserLike::getExerciseId, Collectors.toSet())
            ));

        // 3. Calculer les scores de similarité (Jaccard Index)
        Map<Integer, Double> similarityScores = new HashMap<>();
        for (Map.Entry<Integer, Set<Integer>> entry : userLikesMap.entrySet()) {
            if (entry.getKey().equals(currentUserId)) {
                continue; // Ne pas se comparer à soi-même
            }
            
            Set<Integer> otherUserLikes = entry.getValue();
            
            // Calculer l'intersection (ce que les deux ont aimé)
            Set<Integer> intersection = new HashSet<>(currentUserLikes);
            intersection.retainAll(otherUserLikes);
            
            // Calculer l'union (tous les "likes" des deux)
            Set<Integer> union = new HashSet<>(currentUserLikes);
            union.addAll(otherUserLikes);

            if (union.isEmpty()) {
                similarityScores.put(entry.getKey(), 0.0);
            } else {
                double jaccardScore = (double) intersection.size() / union.size();
                similarityScores.put(entry.getKey(), jaccardScore);
            }
        }

        // 4. Trouver les 10 utilisateurs les plus similaires (les "voisins")
        List<Integer> topSimilarUserIds = similarityScores.entrySet().stream()
            .sorted(Map.Entry.<Integer, Double>comparingByValue().reversed()) // Trier par score
            .limit(10) // Prendre les 10 meilleurs
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
            
        // 5. Générer les recommandations à partir des "voisins"
        Map<Integer, Integer> recommendationScores = new HashMap<>();
        for (Integer similarUserId : topSimilarUserIds) {
            Set<Integer> similarUserLikes = userLikesMap.get(similarUserId);
            
            for (Integer likedExerciseId : similarUserLikes) {
                // Si l'utilisateur actuel n'a PAS déjà aimé cet exercice
                if (!currentUserLikes.contains(likedExerciseId)) {
                    // Augmenter le score de cet exercice
                    recommendationScores.put(likedExerciseId, recommendationScores.getOrDefault(likedExerciseId, 0) + 1);
                }
            }
        }

        // 6. Trier les recommandations par popularité (combien de "voisins" l'ont aimé)
        List<Integer> recommendedExerciseIds = recommendationScores.entrySet().stream()
            .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());

        // 7. Renvoyer les objets Exercice complets
        return exerciseRepository.findAllById(recommendedExerciseIds);
    }
}