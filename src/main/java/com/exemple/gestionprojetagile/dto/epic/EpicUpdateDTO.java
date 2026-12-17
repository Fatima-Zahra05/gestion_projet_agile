
package com.exemple.gestionprojetagile.dto.epic;

import lombok.*;
import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EpicUpdateDTO {

    // Nouveau titre de l'Epic
    @NotBlank(message = "Le titre est obligatoire")
    private String titre;

    // Nouvelle description
    private String description;

    // Permet de désigner ou non cet Epic comme Epic par défaut
    private boolean estParDefaut;
}