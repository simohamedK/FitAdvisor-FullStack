package com.paris8.fitadvisor.repository;

import com.paris8.fitadvisor.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
	Optional<User> findByEmail(String email); // Crucial pour le login
	long countByRole(String role);
	long countByNiveau(String niveau);
}
