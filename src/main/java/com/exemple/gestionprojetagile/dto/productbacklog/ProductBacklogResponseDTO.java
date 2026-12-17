
package com.exemple.gestionprojetagile.dto.productbacklog;

// Importation de Lombok
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductBacklogResponseDTO {

    private Long id;

    private String nom;

    private Long projetId;

    private int nombreEpics;
}
