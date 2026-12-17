package com.exemple.gestionprojetagile.mapper;

import com.exemple.gestionprojetagile.entity.Task;
import com.exemple.gestionprojetagile.entity.UserStory;
import com.exemple.gestionprojetagile.entity.SprintBacklog;
import com.exemple.gestionprojetagile.entity.Utilisateur;

import com.exemple.gestionprojetagile.dto.Task.TaskRequestDTO;
import com.exemple.gestionprojetagile.dto.Task.TaskUpdateDTO;
import com.exemple.gestionprojetagile.dto.Task.TaskResponseDTO;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    // Convertir RequestDTO en entité
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "titre", source = "dto.titre")
    @Mapping(target = "description", source = "dto.description")
    @Mapping(target = "statut", source = "dto.statut")
    @Mapping(target = "userStory", source = "userStory")
    @Mapping(target = "sprintBacklog", source = "sprintBacklog")
    @Mapping(target = "developpeur", source = "developpeur")
    Task toEntity(
            TaskRequestDTO dto,
            UserStory userStory,
            SprintBacklog sprintBacklog,
            Utilisateur developpeur
    );

    // Modifier une entité avec UpdateDTO
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "titre", source = "dto.titre")
    @Mapping(target = "description", source = "dto.description")
    @Mapping(target = "statut", source = "dto.statut")
    @Mapping(target = "userStory", source = "userStory")
    @Mapping(target = "sprintBacklog", source = "sprintBacklog")
    @Mapping(target = "developpeur", source = "developpeur")
    void updateEntity(
            @MappingTarget Task task,
            TaskUpdateDTO dto,
            UserStory userStory,
            SprintBacklog sprintBacklog,
            Utilisateur developpeur
    );

    // Convertir une entité en ResponseDTO
    @Mapping(target = "userStoryId", source = "userStory.id")
    @Mapping(target = "sprintBacklogId", source = "sprintBacklog.id")
    @Mapping(target = "developpeurId", source = "developpeur.id")
    TaskResponseDTO toResponseDTO(Task task);
}