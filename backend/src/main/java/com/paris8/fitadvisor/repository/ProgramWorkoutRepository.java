package com.paris8.fitadvisor.repository;
import com.paris8.fitadvisor.model.ProgramWorkout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

public interface ProgramWorkoutRepository extends JpaRepository<ProgramWorkout, Integer> {
	@Transactional
    void deleteById(Integer id);
}