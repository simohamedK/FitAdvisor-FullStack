package com.paris8.fitadvisor.repository;  

import com.paris8.fitadvisor.model.UserLike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

public interface UserLikeRepository extends JpaRepository<UserLike, Integer> {

    // Trouver tous les "likes" d'un utilisateur
    List<UserLike> findByUserId(Integer userId);
    
    // Trouver un "like" spécifique
    Optional<UserLike> findByUserIdAndExerciseId(Integer userId, Integer exerciseId);

    // Supprimer un "like"
    @Transactional // Nécessaire pour les requêtes de suppression
    void deleteByUserIdAndExerciseId(Integer userId, Integer exerciseId);
}