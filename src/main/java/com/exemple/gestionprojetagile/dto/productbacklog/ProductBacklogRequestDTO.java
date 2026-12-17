package com.exemple.gestionprojetagile.dto.productbacklog;

import lombok.*;
import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductBacklogRequestDTO {

    // Nom obligatoire du ProductBacklog
    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    // Identifiant du projet associé
    @NotNull(message = "L'identifiant du projet est obligatoire")
    private Long projetId;
}
