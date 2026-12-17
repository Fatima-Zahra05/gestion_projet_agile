package com.exemple.gestionprojetagile.mapper;

import com.exemple.gestionprojetagile.entity.Utilisateur;
import com.exemple.gestionprojetagile.enums.Role;

import com.exemple.gestionprojetagile.dto.Utilisateur.UtilisateurRequestDTO;
import com.exemple.gestionprojetagile.dto.Utilisateur.UtilisateurUpdateDTO;
import com.exemple.gestionprojetagile.dto.Utilisateur.UtilisateurResponseDTO;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UtilisateurMapper {

    // Convertir RequestDTO en entité Utilisateur
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "projets", ignore = true)
    @Mapping(target = "sprintBacklogs", ignore = true)
    @Mapping(target = "tasks", ignore = true)
    Utilisateur toEntity(UtilisateurRequestDTO dto);

    // Modifier une entité Utilisateur avec UpdateDTO
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "motDePasse", ignore = true)
    @Mapping(target = "projets", ignore = true)
    @Mapping(target = "sprintBacklogs", ignore = true)
    @Mapping(target = "tasks", ignore = true)
    void updateEntity(
            @MappingTarget Utilisateur utilisateur,
            UtilisateurUpdateDTO dto
    );

    // Convertir une entité Utilisateur en ResponseDTO
    UtilisateurResponseDTO toResponseDTO(Utilisateur utilisateur);

    // Convertir String en Role
    default Role map(String role) {
        return role == null ? null : Role.valueOf(role);
    }

    // Convertir Role en String
    default String map(Role role) {
        return role == null ? null : role.name();
    }
}