
package com.exemple.gestionprojetagile.controller;

import com.exemple.gestionprojetagile.dto.SprintBacklog.SprintBacklogRequestDTO;
import com.exemple.gestionprojetagile.dto.SprintBacklog.SprintBacklogResponseDTO;
import com.exemple.gestionprojetagile.dto.SprintBacklog.SprintBacklogUpdateDTO;
import com.exemple.gestionprojetagile.service.SprintBacklogService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sprint-backlogs")
public class SprintBacklogController {

    private final SprintBacklogService sprintBacklogService;

    public SprintBacklogController(SprintBacklogService sprintBacklogService) {
        this.sprintBacklogService = sprintBacklogService;
    }

    // Ajouter un SprintBacklog
    @PostMapping
    public ResponseEntity<SprintBacklogResponseDTO> ajouter(
            @RequestBody SprintBacklogRequestDTO dto) {

        return new ResponseEntity<>(
                sprintBacklogService.ajouterSprintBacklog(dto),
                HttpStatus.CREATED
        );
    }

    // Afficher tous les SprintBacklogs
    @GetMapping
    public ResponseEntity<List<SprintBacklogResponseDTO>> afficherTous() {

        return ResponseEntity.ok(
                sprintBacklogService.afficherSprintBacklogs()
        );
    }

    // Rechercher un SprintBacklog par ID
    @GetMapping("/{id}")
    public ResponseEntity<SprintBacklogResponseDTO> chercher(@PathVariable Long id) {

        return ResponseEntity.ok(
                sprintBacklogService.chercherSprintBacklog(id)
        );
    }

    // Modifier un SprintBacklog
    @PutMapping("/{id}")
    public ResponseEntity<SprintBacklogResponseDTO> modifier(
            @PathVariable Long id,
            @RequestBody SprintBacklogUpdateDTO dto) {

        return ResponseEntity.ok(
                sprintBacklogService.modifierSprintBacklog(id, dto)
        );
    }

    // Supprimer un SprintBacklog
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {

        sprintBacklogService.supprimerSprintBacklog(id);

        return ResponseEntity.noContent().build();
    }
}
