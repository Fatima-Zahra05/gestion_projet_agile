
package com.exemple.gestionprojetagile.service;

import com.exemple.gestionprojetagile.dto.SprintBacklog.SprintBacklogRequestDTO;
import com.exemple.gestionprojetagile.dto.SprintBacklog.SprintBacklogResponseDTO;
import com.exemple.gestionprojetagile.dto.SprintBacklog.SprintBacklogUpdateDTO;
import com.exemple.gestionprojetagile.entity.SprintBacklog;
import com.exemple.gestionprojetagile.entity.Utilisateur;
import com.exemple.gestionprojetagile.mapper.SprintBacklogMapper;
import com.exemple.gestionprojetagile.repository.SprintBacklogRepository;
import com.exemple.gestionprojetagile.repository.UtilisateurRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class SprintBacklogService {

    private final SprintBacklogRepository sprintBacklogRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final SprintBacklogMapper sprintBacklogMapper;

    public SprintBacklogService(
            SprintBacklogRepository sprintBacklogRepository,
            UtilisateurRepository utilisateurRepository,
            SprintBacklogMapper sprintBacklogMapper) {

        this.sprintBacklogRepository = sprintBacklogRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.sprintBacklogMapper = sprintBacklogMapper;
    }

    // Ajouter un SprintBacklog
    public SprintBacklogResponseDTO ajouterSprintBacklog(
            SprintBacklogRequestDTO dto) {

        Utilisateur scrumMaster = utilisateurRepository
                .findById(dto.getScrumMasterId())
                .orElseThrow(() -> new RuntimeException("Scrum Master introuvable"));

        SprintBacklog sprintBacklog =
                sprintBacklogMapper.toEntity(dto, scrumMaster);

        sprintBacklog = sprintBacklogRepository.save(sprintBacklog);

        return sprintBacklogMapper.toResponseDTO(sprintBacklog);
    }

    // Afficher tous les SprintBacklogs
    public List<SprintBacklogResponseDTO> afficherSprintBacklogs() {

        return sprintBacklogRepository.findAll()
                .stream()
                .map(sprintBacklogMapper::toResponseDTO)
                .toList();
    }

    // Rechercher un SprintBacklog par son ID
    public SprintBacklogResponseDTO chercherSprintBacklog(Long id) {

        SprintBacklog sprintBacklog = sprintBacklogRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("SprintBacklog introuvable"));

        return sprintBacklogMapper.toResponseDTO(sprintBacklog);
    }

    // Modifier un SprintBacklog
    public SprintBacklogResponseDTO modifierSprintBacklog(
            Long id,
            SprintBacklogUpdateDTO dto) {

        SprintBacklog sprintBacklog = sprintBacklogRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("SprintBacklog introuvable"));

        Utilisateur scrumMaster = utilisateurRepository
                .findById(dto.getScrumMasterId())
                .orElseThrow(() -> new RuntimeException("Scrum Master introuvable"));

        sprintBacklogMapper.updateEntity(sprintBacklog, dto, scrumMaster);

        sprintBacklog = sprintBacklogRepository.save(sprintBacklog);

        return sprintBacklogMapper.toResponseDTO(sprintBacklog);
    }

    // Supprimer un SprintBacklog
    public void supprimerSprintBacklog(Long id) {

        SprintBacklog sprintBacklog = sprintBacklogRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("SprintBacklog introuvable"));

        sprintBacklogRepository.delete(sprintBacklog);
    }
}
