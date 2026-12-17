
package com.exemple.gestionprojetagile.dto.userstory;

import lombok.*;
import jakarta.validation.constraints.*;

import com.exemple.gestionprojetagile.enums.EtatUserStory;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserStoryRequestDTO {

    // Titre de la UserStory
    @NotBlank(message = "Le titre est obligatoire")
    private String titre;

    // Description de la UserStory
    private String description;

    // Priorité de la UserStory
    @NotBlank(message = "La priorité est obligatoire")
    private String priorite;

    // Etat de la UserStory
    @NotNull(message = "L'état est obligatoire")
    private EtatUserStory etat;

    // Identifiant du ProductBacklog
    // Nécessaire pour rechercher l'Epic par défaut
    @NotNull(message = "L'identifiant du ProductBacklog est obligatoire")
    private Long productBacklogId;

    // Identifiant de l'Epic
    // Facultatif : si absent, l'Epic par défaut sera utilisé
    private Long epicId;
}
