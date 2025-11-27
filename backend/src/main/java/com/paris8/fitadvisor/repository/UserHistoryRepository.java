package com.paris8.fitadvisor.repository; 

import com.paris8.fitadvisor.model.UserHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserHistoryRepository extends JpaRepository<UserHistory, Integer> {
    
    // Trouver l'historique par ID utilisateur, trié par date
    List<UserHistory> findByUserIdOrderByDateDesc(Integer userId);
}