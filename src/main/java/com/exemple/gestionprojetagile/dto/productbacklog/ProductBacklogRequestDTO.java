package com.exemple.gestionprojetagile.dto.productbacklog;


import lombok.*;
import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductBacklogRequestDTO {


    @NotBlank(message = "Le nom est obligatoire")
    private String nom;


    @NotNull(message = "L'identifiant du projet est obligatoire")
    private Long projetId;
}