
package com.exemple.gestionprojetagile.mapper;

import com.exemple.gestionprojetagile.entity.Utilisateur;
import com.exemple.gestionprojetagile.enums.Role;

import com.exemple.gestionprojetagile.dto.Utilisateur.UtilisateurRequestDTO;
import com.exemple.gestionprojetagile.dto.Utilisateur.UtilisateurUpdateDTO;
import com.exemple.gestionprojetagile.dto.Utilisateur.UtilisateurResponseDTO;

import org.springframework.stereotype.Component;

@Component
public class UtilisateurMapper {

    // Convertir RequestDTO en entité Utilisateur
    public Utilisateur toEntity(UtilisateurRequestDTO dto) {

        Utilisateur utilisateur = new Utilisateur();

        utilisateur.setNom(dto.getNom());
        utilisateur.setPrenom(dto.getPrenom());
        utilisateur.setEmail(dto.getEmail());
        utilisateur.setMotDePasse(dto.getMotDePasse());
        utilisateur.setRole(Role.valueOf(dto.getRole()));

        return utilisateur;
    }

    // Modifier une entité Utilisateur avec UpdateDTO
    public void updateEntity(Utilisateur utilisateur, UtilisateurUpdateDTO dto) {

        utilisateur.setNom(dto.getNom());
        utilisateur.setPrenom(dto.getPrenom());
        utilisateur.setEmail(dto.getEmail());
        utilisateur.setRole(Role.valueOf(dto.getRole()));
    }

    // Convertir une entité Utilisateur en ResponseDTO
    public UtilisateurResponseDTO toResponseDTO(Utilisateur utilisateur) {

        UtilisateurResponseDTO dto = new UtilisateurResponseDTO();

        dto.setId(utilisateur.getId());
        dto.setNom(utilisateur.getNom());
        dto.setPrenom(utilisateur.getPrenom());
        dto.setEmail(utilisateur.getEmail());
        dto.setRole(utilisateur.getRole().name());

        return dto;
    }
}
