
package com.exemple.gestionprojetagile.mapper;

import com.exemple.gestionprojetagile.entity.Task;
import com.exemple.gestionprojetagile.entity.UserStory;
import com.exemple.gestionprojetagile.entity.SprintBacklog;
import com.exemple.gestionprojetagile.entity.Utilisateur;

import com.exemple.gestionprojetagile.dto.Task.TaskRequestDTO;
import com.exemple.gestionprojetagile.dto.Task.TaskUpdateDTO;
import com.exemple.gestionprojetagile.dto.Task.TaskResponseDTO;

import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    // Convertir RequestDTO en entité
    public Task toEntity(
            TaskRequestDTO dto,
            UserStory userStory,
            SprintBacklog sprintBacklog,
            Utilisateur developpeur) {

        Task task = new Task();

        task.setTitre(dto.getTitre());
        task.setDescription(dto.getDescription());
        task.setStatut(dto.getStatut());
        task.setUserStory(userStory);
        task.setSprintBacklog(sprintBacklog);
        task.setDeveloppeur(developpeur);

        return task;
    }

    // Modifier une entité avec UpdateDTO
    public void updateEntity(
            Task task,
            TaskUpdateDTO dto,
            UserStory userStory,
            SprintBacklog sprintBacklog,
            Utilisateur developpeur) {

        task.setTitre(dto.getTitre());
        task.setDescription(dto.getDescription());
        task.setStatut(dto.getStatut());
        task.setUserStory(userStory);
        task.setSprintBacklog(sprintBacklog);
        task.setDeveloppeur(developpeur);
    }

    // Convertir une entité en ResponseDTO
    public TaskResponseDTO toResponseDTO(Task task) {

        TaskResponseDTO dto = new TaskResponseDTO();

        dto.setId(task.getId());
        dto.setTitre(task.getTitre());
        dto.setDescription(task.getDescription());
        dto.setStatut(task.getStatut());

        if (task.getUserStory() != null) {
            dto.setUserStoryId(task.getUserStory().getId());
        }

        if (task.getSprintBacklog() != null) {
            dto.setSprintBacklogId(task.getSprintBacklog().getId());
        }

        if (task.getDeveloppeur() != null) {
            dto.setDeveloppeurId(task.getDeveloppeur().getId());
        }

        return dto;
    }
}
