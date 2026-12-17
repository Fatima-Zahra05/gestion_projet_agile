
package com.exemple.gestionprojetagile.controller;

import com.exemple.gestionprojetagile.dto.epic.*;
import com.exemple.gestionprojetagile.service.EpicService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/epics")
public class EpicController {

    private final EpicService epicService;

    // Injection du service par constructeur
    public EpicController(EpicService epicService) {
        this.epicService = epicService;
    }

    // Ajouter un Epic
    @PostMapping
    public ResponseEntity<EpicResponseDTO> creer(
            @Valid @RequestBody EpicRequestDTO dto) {

        EpicResponseDTO response = epicService.creer(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Afficher tous les Epics
    @GetMapping
    public ResponseEntity<List<EpicResponseDTO>> afficherTous() {

        return ResponseEntity.ok(epicService.afficherTous());
    }

    // Afficher les Epics d'un ProductBacklog
    @GetMapping("/product-backlog/{productBacklogId}")
    public ResponseEntity<List<EpicResponseDTO>> afficherParProductBacklog(
            @PathVariable Long productBacklogId) {

        return ResponseEntity.ok(
                epicService.afficherParProductBacklog(productBacklogId)
        );
    }

    // Afficher un Epic par son identifiant
    @GetMapping("/{id}")
    public ResponseEntity<EpicResponseDTO> afficherParId(
            @PathVariable Long id) {

        return ResponseEntity.ok(epicService.afficherParId(id));
    }

    // Modifier un Epic
    @PutMapping("/{id}")
    public ResponseEntity<EpicResponseDTO> modifier(
            @PathVariable Long id,
            @Valid @RequestBody EpicUpdateDTO dto) {

        return ResponseEntity.ok(epicService.modifier(id, dto));
    }

    // Supprimer un Epic
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {

        epicService.supprimer(id);

        return ResponseEntity.noContent().build();
    }
}