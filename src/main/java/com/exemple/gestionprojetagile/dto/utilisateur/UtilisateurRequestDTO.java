
package com.exemple.gestionprojetagile.dto.Utilisateur;

import lombok.Data;

@Data
public class UtilisateurRequestDTO {

    private String nom;

    private String prenom;

    private String email;

    private String motDePasse;

    private String role;
}
