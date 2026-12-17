
package com.exemple.gestionprojetagile.controller;

import com.exemple.gestionprojetagile.dto.Utilisateur.UtilisateurRequestDTO;
import com.exemple.gestionprojetagile.dto.Utilisateur.UtilisateurUpdateDTO;
import com.exemple.gestionprojetagile.dto.Utilisateur.UtilisateurResponseDTO;

import com.exemple.gestionprojetagile.service.UtilisateurService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    public UtilisateurController(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    // Ajouter un utilisateur
    @PostMapping
    public ResponseEntity<UtilisateurResponseDTO> ajouterUtilisateur(
            @RequestBody UtilisateurRequestDTO dto) {

        UtilisateurResponseDTO utilisateur = utilisateurService.ajouterUtilisateur(dto);

        return new ResponseEntity<>(utilisateur, HttpStatus.CREATED);
    }

    // Afficher tous les utilisateurs
    @GetMapping
    public ResponseEntity<List<UtilisateurResponseDTO>> afficherUtilisateurs() {

        List<UtilisateurResponseDTO> utilisateurs = utilisateurService.afficherUtilisateurs();

        return ResponseEntity.ok(utilisateurs);
    }

    // Chercher un utilisateur par son ID
    @GetMapping("/{id}")
    public ResponseEntity<UtilisateurResponseDTO> chercherUtilisateur(
            @PathVariable Long id) {

        UtilisateurResponseDTO utilisateur = utilisateurService.chercherUtilisateur(id);

        return ResponseEntity.ok(utilisateur);
    }

    // Modifier un utilisateur
    @PutMapping("/{id}")
    public ResponseEntity<UtilisateurResponseDTO> modifierUtilisateur(
            @PathVariable Long id,
            @RequestBody UtilisateurUpdateDTO dto) {

        UtilisateurResponseDTO utilisateur = utilisateurService.modifierUtilisateur(id, dto);

        return ResponseEntity.ok(utilisateur);
    }

    // Supprimer un utilisateur
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerUtilisateur(@PathVariable Long id) {

        utilisateurService.supprimerUtilisateur(id);

        return ResponseEntity.noContent().build();
    }
}
