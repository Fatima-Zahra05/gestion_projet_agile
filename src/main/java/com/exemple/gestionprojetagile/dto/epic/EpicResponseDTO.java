
package com.exemple.gestionprojetagile.dto.epic;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EpicResponseDTO {

    private Long id;

    private String titre;

    private String description;

    private boolean estParDefaut;

    private Long productBacklogId;

    private int nombreUserStories;
}