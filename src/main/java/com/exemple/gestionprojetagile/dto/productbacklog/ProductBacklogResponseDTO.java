package com.exemple.gestionprojetagile.dto.productbacklog;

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