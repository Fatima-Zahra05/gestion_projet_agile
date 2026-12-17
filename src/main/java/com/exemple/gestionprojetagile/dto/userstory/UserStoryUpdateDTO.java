
package com.exemple.gestionprojetagile.dto.userstory;

import lombok.*;
import jakarta.validation.constraints.*;

import com.exemple.gestionprojetagile.enums.EtatUserStory;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserStoryUpdateDTO {

    // Nouveau titre
    @NotBlank(message = "Le titre est obligatoire")
    private String titre;

    // Nouvelle description
    private String description;

    // Nouvelle priorité
    @NotBlank(message = "La priorité est obligatoire")
    private String priorite;

    // Nouvel état
    @NotNull(message = "L'état est obligatoire")
    private EtatUserStory etat;

    // Nouvel Epic (facultatif)
    // Si null, l'Epic actuel est conservé
    private Long epicId;
}
