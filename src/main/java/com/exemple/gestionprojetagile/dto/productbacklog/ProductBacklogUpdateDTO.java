
package com.exemple.gestionprojetagile.dto.productbacklog;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductBacklogUpdateDTO {


    // Le nom est obligatoire et ne doit pas être vide
    @NotBlank(message = "Le nom est obligatoire")
    private String nom;
}
