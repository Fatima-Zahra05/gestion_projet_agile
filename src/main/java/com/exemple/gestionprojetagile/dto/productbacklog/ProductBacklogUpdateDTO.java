package com.exemple.gestionprojetagile.dto.productbacklog;

import lombok.*;
import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductBacklogUpdateDTO {

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;
}
