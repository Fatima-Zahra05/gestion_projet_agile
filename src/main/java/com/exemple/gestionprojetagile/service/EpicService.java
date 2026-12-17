
package com.exemple.gestionprojetagile.service;

import com.exemple.gestionprojetagile.entity.Epic;
import com.exemple.gestionprojetagile.entity.ProductBacklog;

import com.exemple.gestionprojetagile.dto.epic.*;

import com.exemple.gestionprojetagile.mapper.EpicMapper;

import com.exemple.gestionprojetagile.repository.EpicRepository;
import com.exemple.gestionprojetagile.repository.ProductBacklogRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class EpicService {

    private final EpicRepository epicRepository;
    private final ProductBacklogRepository productBacklogRepository;
    private final EpicMapper epicMapper;

    // Injection des dépendances par constructeur
    public EpicService(
            EpicRepository epicRepository,
            ProductBacklogRepository productBacklogRepository,
            EpicMapper epicMapper
    ) {
        this.epicRepository = epicRepository;
        this.productBacklogRepository = productBacklogRepository;
        this.epicMapper = epicMapper;
    }

    // Ajouter un Epic
    public EpicResponseDTO creer(EpicRequestDTO dto) {

        // Vérifier si le ProductBacklog existe
        ProductBacklog backlog = productBacklogRepository
                .findById(dto.getProductBacklogId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "ProductBacklog introuvable"
                ));

        // Vérifier si un Epic par défaut existe déjà
        if (dto.isEstParDefaut()
                && epicRepository.existsByProductBacklogIdAndEstParDefautTrue(
                backlog.getId())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Un Epic par défaut existe déjà pour ce ProductBacklog"
            );
        }

        // Conversion DTO vers Entity
        Epic epic = epicMapper.toEntity(dto);

        // Associer l'Epic au ProductBacklog
        epic.setProductBacklog(backlog);

        // Enregistrer l'Epic
        Epic epicEnregistre = epicRepository.save(epic);

        // Ajouter l'Epic dans la liste du ProductBacklog
        backlog.getEpics().add(epicEnregistre);

        // Retourner le DTO
        return epicMapper.toDTO(epicEnregistre);
    }

    // Afficher tous les Epics
    @Transactional(readOnly = true)
    public List<EpicResponseDTO> afficherTous() {

        return epicRepository.findAll()
                .stream()
                .map(epicMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Afficher les Epics d'un ProductBacklog
    @Transactional(readOnly = true)
    public List<EpicResponseDTO> afficherParProductBacklog(Long productBacklogId) {

        if (!productBacklogRepository.existsById(productBacklogId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "ProductBacklog introuvable"
            );
        }

        return epicRepository.findByProductBacklogId(productBacklogId)
                .stream()
                .map(epicMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Afficher un Epic par son identifiant
    @Transactional(readOnly = true)
    public EpicResponseDTO afficherParId(Long id) {

        Epic epic = epicRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Epic introuvable"
                ));

        return epicMapper.toDTO(epic);
    }

    // Modifier un Epic
    public EpicResponseDTO modifier(Long id, EpicUpdateDTO dto) {

        Epic epic = epicRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Epic introuvable"
                ));

        // Vérifier qu'on ne désigne pas un deuxième Epic par défaut
        if (dto.isEstParDefaut()
                && !epic.isEstParDefaut()
                && epicRepository.existsByProductBacklogIdAndEstParDefautTrue(
                epic.getProductBacklog().getId())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Un Epic par défaut existe déjà pour ce ProductBacklog"
            );
        }

        // Mettre à jour les informations de l'Epic
        epicMapper.updateEntity(dto, epic);

        // Enregistrer les modifications
        Epic epicModifie = epicRepository.save(epic);

        return epicMapper.toDTO(epicModifie);
    }

    // Supprimer un Epic
    public void supprimer(Long id) {

        Epic epic = epicRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Epic introuvable"
                ));

        // Un Epic par défaut ne peut pas être supprimé
        if (epic.isEstParDefaut()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Impossible de supprimer l'Epic par défaut"
            );
        }

        // Vérifier si l'Epic contient des UserStories
        if (epic.getUserStories() != null
                && !epic.getUserStories().isEmpty()) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Impossible de supprimer un Epic qui contient des UserStories"
            );
        }

        // Supprimer l'Epic
        epicRepository.delete(epic);
    }
}