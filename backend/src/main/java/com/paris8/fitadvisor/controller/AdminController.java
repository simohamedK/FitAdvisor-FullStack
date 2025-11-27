//package com.paris8.fitadvisor.controller;
package com.paris8.fitadvisor.controller; // ⚠️ Vérifiez votre package

import com.paris8.fitadvisor.model.User;
import com.paris8.fitadvisor.model.dto.AdminUserDTO;
import com.paris8.fitadvisor.repository.UserRepository;
import com.paris8.fitadvisor.service.AdminStatsService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:4200")
public class AdminController {

 @Autowired
 private UserRepository userRepository;
 @Autowired
 private PasswordEncoder passwordEncoder;
 @Autowired
 private AdminStatsService adminStatsService;
 
 @GetMapping("/stats")
 @PreAuthorize("hasAuthority('ADMIN')")
 public Map<String, Long> getStats() {
     return adminStatsService.getDashboardStats();
 }
 
 // Endpoint pour récupérer TOUS les utilisateurs
 @GetMapping("/users")
 @PreAuthorize("hasAuthority('ADMIN')") // Sécurisé pour l'admin
 public List<User> getAllUsers() {
     return userRepository.findAll();
 }

// 4. AJOUTER LA MÉTHODE DE CRÉATION (POST) 
 @PostMapping("/users")
 @PreAuthorize("hasAuthority('ADMIN')")
 public ResponseEntity<User> createUser(@RequestBody AdminUserDTO userDTO) {
     User newUser = new User();
     newUser.setName(userDTO.getName());
     newUser.setEmail(userDTO.getEmail());
     // Hasher le mot de passe avant de le sauvegarder
     newUser.setPassword(passwordEncoder.encode(userDTO.getPassword()));
     newUser.setRole(userDTO.getRole()); // "ADMIN" ou "USER"
     newUser.setObjectif(userDTO.getObjectif());
     newUser.setNiveau(userDTO.getNiveau());
     newUser.setPoids(userDTO.getPoids());
     newUser.setTaille(userDTO.getTaille());
     
     User savedUser = userRepository.save(newUser);
     return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
 }

 // 5. AJOUTER LA MÉTHODE DE MISE À JOUR (PUT) 
 @PutMapping("/users/{id}")
 @PreAuthorize("hasAuthority('ADMIN')")
 public ResponseEntity<User> updateUser(@PathVariable Integer id, @RequestBody AdminUserDTO userDTO) {

	 //System.out.println("3. DTO reçu - Poids: " + userDTO.getPoids() + ", Taille: " + userDTO.getTaille());
	 
     return userRepository.findById(id).map(user -> {
         user.setName(userDTO.getName());
         user.setEmail(userDTO.getEmail());
         user.setRole(userDTO.getRole());
         user.setObjectif(userDTO.getObjectif());
         user.setNiveau(userDTO.getNiveau());
         user.setPoids(userDTO.getPoids());
         user.setTaille(userDTO.getTaille());
         
         
         // Optionnel: Gérer la mise à jour du mot de passe si un nouveau est fourni
         if (userDTO.getPassword() != null && !userDTO.getPassword().isEmpty()) {
             user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
         }

         User updatedUser = userRepository.save(user);
         return ResponseEntity.ok(updatedUser);

     }).orElse(ResponseEntity.notFound().build());
 }
 
 // Endpoint pour supprimer un utilisateur
 @DeleteMapping("/users/{id}")
 @PreAuthorize("hasAuthority('ADMIN')")
 public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
     userRepository.deleteById(id);
     return ResponseEntity.ok().build();
 }
 
}