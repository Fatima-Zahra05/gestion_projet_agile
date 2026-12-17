
package com.exemple.gestionprojetagile.controller;

import com.exemple.gestionprojetagile.dto.Projet.ProjetRequestDTO;
import com.exemple.gestionprojetagile.dto.Projet.ProjetUpdateDTO;
import com.exemple.gestionprojetagile.dto.Projet.ProjetResponseDTO;
import com.exemple.gestionprojetagile.service.ProjetService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projets")
public class ProjetController {

    private final ProjetService projetService;

    public ProjetController(ProjetService projetService) {
        this.projetService = projetService;
    }

    // Ajouter un projet
    @PostMapping
    public ResponseEntity<ProjetResponseDTO> ajouterProjet(
            @RequestBody ProjetRequestDTO dto) {

        ProjetResponseDTO projet = projetService.ajouterProjet(dto);

        return new ResponseEntity<>(projet, HttpStatus.CREATED);
    }

    // Afficher tous les projets
    @GetMapping
    public ResponseEntity<List<ProjetResponseDTO>> afficherProjets() {

        List<ProjetResponseDTO> projets = projetService.afficherProjets();

        return ResponseEntity.ok(projets);
    }

    // Chercher un projet par son ID
    @GetMapping("/{id}")
    public ResponseEntity<ProjetResponseDTO> chercherProjet(
            @PathVariable Long id) {

        ProjetResponseDTO projet = projetService.chercherProjet(id);

        return ResponseEntity.ok(projet);
    }

    // Modifier un projet
    @PutMapping("/{id}")
    public ResponseEntity<ProjetResponseDTO> modifierProjet(
            @PathVariable Long id,
            @RequestBody ProjetUpdateDTO dto) {

        ProjetResponseDTO projet = projetService.modifierProjet(id, dto);

        return ResponseEntity.ok(projet);
    }

    // Supprimer un projet
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerProjet(@PathVariable Long id) {

        projetService.supprimerProjet(id);

        return ResponseEntity.noContent().build();
    }
}
