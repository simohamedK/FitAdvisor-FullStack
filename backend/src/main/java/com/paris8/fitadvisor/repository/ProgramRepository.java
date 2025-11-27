package com.paris8.fitadvisor.repository;
import com.paris8.fitadvisor.model.Program;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProgramRepository extends JpaRepository<Program, Integer> {
    // On peut ajouter des recherches par niveau
    List<Program> findByLevel(String level);
}