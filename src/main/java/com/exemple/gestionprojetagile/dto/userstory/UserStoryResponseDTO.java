
package com.exemple.gestionprojetagile.dto.userstory;

import lombok.*;

import com.exemple.gestionprojetagile.enums.EtatUserStory;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserStoryResponseDTO {

    private Long id;

    private String titre;

    private String description;

    private String priorite;

    private EtatUserStory etat;

    private Long epicId;

    private String epicTitre;
}
