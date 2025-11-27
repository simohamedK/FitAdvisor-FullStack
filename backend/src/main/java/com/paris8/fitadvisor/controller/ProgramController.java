package com.paris8.fitadvisor.controller;

import com.paris8.fitadvisor.model.Program;
import com.paris8.fitadvisor.repository.ProgramRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/programs")
@CrossOrigin(origins = "http://localhost:4200")
public class ProgramController {

    @Autowired
    private ProgramRepository programRepository;

    // GET /api/programs : Récupère tous les programmes
    @GetMapping
    public List<Program> getAllPrograms() {
        return programRepository.findAll();
    }
    
    // GET /api/programs/{id} : Récupère un programme spécifique
    @GetMapping("/{id}")
    public ResponseEntity<Program> getProgramById(@PathVariable Integer id) {
        // .findById() renvoie un Optional, on le gère
        return programRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}