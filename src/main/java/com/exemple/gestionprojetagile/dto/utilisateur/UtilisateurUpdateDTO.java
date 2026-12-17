
package com.exemple.gestionprojetagile.dto.Utilisateur;

import lombok.Data;

@Data
public class UtilisateurUpdateDTO {

    private String nom;

    private String prenom;

    private String email;

    private String role;
}
