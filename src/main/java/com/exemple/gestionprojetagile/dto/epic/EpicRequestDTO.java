
package com.exemple.gestionprojetagile.dto.epic;

import lombok.*;
import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EpicRequestDTO {

    // Titre de l'Epic
    @NotBlank(message = "Le titre est obligatoire")
    private String titre;

    // Description de l'Epic
    private String description;

    // Identifiant du ProductBacklog auquel appartient l'Epic
    @NotNull(message = "L'identifiant du ProductBacklog est obligatoire")
    private Long productBacklogId;

    // Indique si cet Epic est l'Epic par défaut
    private boolean estParDefaut;
}