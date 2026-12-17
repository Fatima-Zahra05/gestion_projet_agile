package com.exemple.gestionprojetagile.mapper;

import com.exemple.gestionprojetagile.entity.SprintBacklog;
import com.exemple.gestionprojetagile.entity.Utilisateur;

import com.exemple.gestionprojetagile.dto.SprintBacklog.SprintBacklogRequestDTO;
import com.exemple.gestionprojetagile.dto.SprintBacklog.SprintBacklogUpdateDTO;
import com.exemple.gestionprojetagile.dto.SprintBacklog.SprintBacklogResponseDTO;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface SprintBacklogMapper {

    // Convertir RequestDTO en entité
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "nom", source = "dto.nom")
    @Mapping(target = "scrumMaster", source = "scrumMaster")
    @Mapping(target = "userStories", ignore = true)
    SprintBacklog toEntity(
            SprintBacklogRequestDTO dto,
            Utilisateur scrumMaster
    );

    // Modifier une entité avec UpdateDTO
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "nom", source = "dto.nom")
    @Mapping(target = "scrumMaster", source = "scrumMaster")
    @Mapping(target = "userStories", ignore = true)
    void updateEntity(
            @MappingTarget SprintBacklog sprintBacklog,
            SprintBacklogUpdateDTO dto,
            Utilisateur scrumMaster
    );

    // Convertir une entité en ResponseDTO
    @Mapping(target = "scrumMasterId", source = "scrumMaster.id")
    SprintBacklogResponseDTO toResponseDTO(SprintBacklog sprintBacklog);
}