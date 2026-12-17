
package com.exemple.gestionprojetagile.controller;

// Importation des DTO


import com.exemple.gestionprojetagile.service.ProductBacklogService;

// Importation des annotations Spring Web
import org.springframework.web.bind.annotation.*;

// Importation de ResponseEntity
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;

// Importation de la validation
import jakarta.validation.Valid;
import com.exemple.gestionprojetagile.dto.productbacklog.*;

@RestController
@RequestMapping("/api/product-backlogs")
public class ProductBacklogController {

    // Déclaration du Service
    private final ProductBacklogService productBacklogService;

    // Injection du Service par constructeur
    public ProductBacklogController(
            ProductBacklogService productBacklogService) {

        this.productBacklogService = productBacklogService;
    }

    // 1. Créer un ProductBacklog
    @PostMapping
    public ResponseEntity<ProductBacklogResponseDTO> creer(
            @Valid @RequestBody ProductBacklogRequestDTO dto) {

        ProductBacklogResponseDTO resultat =
                productBacklogService.creer(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(resultat);
    }

    // 2. Afficher tous les ProductBacklogs
    @GetMapping
    public ResponseEntity<List<ProductBacklogResponseDTO>> afficherTous() {

        return ResponseEntity.ok(
                productBacklogService.afficherTous()
        );
    }

    // 3. Afficher un ProductBacklog par ID
    @GetMapping("/{id}")
    public ResponseEntity<ProductBacklogResponseDTO> afficherParId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                productBacklogService.afficherParId(id)
        );
    }

    // 4. Modifier un ProductBacklog
    @PutMapping("/{id}")
    public ResponseEntity<ProductBacklogResponseDTO> modifier(
            @PathVariable Long id,
            @Valid @RequestBody ProductBacklogUpdateDTO dto) {

        return ResponseEntity.ok(
                productBacklogService.modifier(id, dto)
        );
    }

    // 5. Supprimer un ProductBacklog
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(
            @PathVariable Long id) {

        productBacklogService.supprimer(id);

        return ResponseEntity.noContent().build();
    }
}
