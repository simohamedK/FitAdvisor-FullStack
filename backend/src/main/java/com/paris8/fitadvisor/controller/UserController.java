package com.paris8.fitadvisor.controller;

import com.paris8.fitadvisor.model.User;
import com.paris8.fitadvisor.model.dto.ProfileUpdateRequest;
import com.paris8.fitadvisor.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // Récupérer le profil de l'utilisateur actuellement connecté
    @GetMapping("/me")
    public ResponseEntity<User> getMyProfile(Authentication authentication) {
        String userEmail = authentication.getName();
        return userRepository.findByEmail(userEmail)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Mettre à jour le profil (objectif, niveau, etc.) [cite: 81]
    @PutMapping("/me")
    public ResponseEntity<User> updateMyProfile(Authentication authentication, @RequestBody ProfileUpdateRequest request) {
        String userEmail = authentication.getName();
        User user = userRepository.findByEmail(userEmail).orElseThrow();
        
        user.setObjectif(request.getObjectif());
        user.setNiveau(request.getNiveau());
        user.setPoids(request.getPoids());
        user.setTaille(request.getTaille());
        
        User updatedUser = userRepository.save(user);
        return ResponseEntity.ok(updatedUser);
    }
    
}