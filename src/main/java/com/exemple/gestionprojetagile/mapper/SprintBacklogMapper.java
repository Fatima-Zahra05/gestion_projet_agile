
package com.exemple.gestionprojetagile.mapper;

import com.exemple.gestionprojetagile.entity.SprintBacklog;
import com.exemple.gestionprojetagile.entity.Utilisateur;

import com.exemple.gestionprojetagile.dto.SprintBacklog.SprintBacklogRequestDTO;
import com.exemple.gestionprojetagile.dto.SprintBacklog.SprintBacklogUpdateDTO;
import com.exemple.gestionprojetagile.dto.SprintBacklog.SprintBacklogResponseDTO;

import org.springframework.stereotype.Component;

@Component
public class SprintBacklogMapper {

    // Convertir RequestDTO en entité
    public SprintBacklog toEntity(
            SprintBacklogRequestDTO dto,
            Utilisateur scrumMaster) {

        SprintBacklog sprintBacklog = new SprintBacklog();

        sprintBacklog.setNom(dto.getNom());
        sprintBacklog.setScrumMaster(scrumMaster);

        return sprintBacklog;
    }

    // Modifier une entité avec UpdateDTO
    public void updateEntity(
            SprintBacklog sprintBacklog,
            SprintBacklogUpdateDTO dto,
            Utilisateur scrumMaster) {

        sprintBacklog.setNom(dto.getNom());
        sprintBacklog.setScrumMaster(scrumMaster);
    }

    // Convertir une entité en ResponseDTO
    public SprintBacklogResponseDTO toResponseDTO(
            SprintBacklog sprintBacklog) {

        SprintBacklogResponseDTO dto = new SprintBacklogResponseDTO();

        dto.setId(sprintBacklog.getId());
        dto.setNom(sprintBacklog.getNom());

        if (sprintBacklog.getScrumMaster() != null) {
            dto.setScrumMasterId(
                    sprintBacklog.getScrumMaster().getId()
            );
        }

        return dto;
    }
}
