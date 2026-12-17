
package com.exemple.gestionprojetagile.controller;

import com.exemple.gestionprojetagile.dto.userstory.*;
import com.exemple.gestionprojetagile.service.UserStoryService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user-stories")
public class UserStoryController {

    private final UserStoryService userStoryService;

    // Injection du service par constructeur
    public UserStoryController(UserStoryService userStoryService) {
        this.userStoryService = userStoryService;
    }

    // Ajouter une UserStory
    @PostMapping
    public ResponseEntity<UserStoryResponseDTO> creer(
            @Valid @RequestBody UserStoryRequestDTO dto) {

        UserStoryResponseDTO response = userStoryService.creer(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Afficher toutes les UserStories
    @GetMapping
    public ResponseEntity<List<UserStoryResponseDTO>> afficherTous() {

        return ResponseEntity.ok(userStoryService.afficherTous());
    }

    // Afficher une UserStory par son identifiant
    @GetMapping("/{id}")
    public ResponseEntity<UserStoryResponseDTO> afficherParId(
            @PathVariable Long id) {

        return ResponseEntity.ok(userStoryService.afficherParId(id));
    }

    // Afficher les UserStories d'un Epic
    @GetMapping("/epic/{epicId}")
    public ResponseEntity<List<UserStoryResponseDTO>> afficherParEpic(
            @PathVariable Long epicId) {

        return ResponseEntity.ok(
                userStoryService.afficherParEpic(epicId)
        );
    }

    // Modifier une UserStory
    @PutMapping("/{id}")
    public ResponseEntity<UserStoryResponseDTO> modifier(
            @PathVariable Long id,
            @Valid @RequestBody UserStoryUpdateDTO dto) {

        return ResponseEntity.ok(
                userStoryService.modifier(id, dto)
        );
    }

    // Supprimer une UserStory
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {

        userStoryService.supprimer(id);

        return ResponseEntity.noContent().build();
    }
}
