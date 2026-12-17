
package com.exemple.gestionprojetagile.service;

import com.exemple.gestionprojetagile.entity.UserStory;
import com.exemple.gestionprojetagile.entity.Epic;
import com.exemple.gestionprojetagile.entity.ProductBacklog;

import com.exemple.gestionprojetagile.dto.userstory.*;

import com.exemple.gestionprojetagile.mapper.UserStoryMapper;

import com.exemple.gestionprojetagile.repository.UserStoryRepository;
import com.exemple.gestionprojetagile.repository.EpicRepository;
import com.exemple.gestionprojetagile.repository.ProductBacklogRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserStoryService {

    private final UserStoryRepository userStoryRepository;
    private final EpicRepository epicRepository;
    private final ProductBacklogRepository productBacklogRepository;
    private final UserStoryMapper userStoryMapper;

    // Injection des dépendances par constructeur
    public UserStoryService(
            UserStoryRepository userStoryRepository,
            EpicRepository epicRepository,
            ProductBacklogRepository productBacklogRepository,
            UserStoryMapper userStoryMapper) {

        this.userStoryRepository = userStoryRepository;
        this.epicRepository = epicRepository;
        this.productBacklogRepository = productBacklogRepository;
        this.userStoryMapper = userStoryMapper;
    }

    // Créer une UserStory
    public UserStoryResponseDTO creer(UserStoryRequestDTO dto) {

        // Vérifier si le ProductBacklog existe
        ProductBacklog backlog = productBacklogRepository
                .findById(dto.getProductBacklogId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "ProductBacklog introuvable"
                ));

        Epic epic;

        // Si un Epic est fourni, le rechercher
        if (dto.getEpicId() != null) {

            epic = epicRepository.findById(dto.getEpicId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Epic introuvable"
                    ));

            // Vérifier que l'Epic appartient au ProductBacklog indiqué
            if (epic.getProductBacklog() == null
                    || !Objects.equals(
                    epic.getProductBacklog().getId(),
                    backlog.getId())) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Cet Epic n'appartient pas à ce ProductBacklog"
                );
            }

        } else {

            // Aucun Epic fourni : rechercher l'Epic par défaut
            epic = epicRepository
                    .findByProductBacklogIdAndEstParDefautTrue(backlog.getId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.CONFLICT,
                            "Aucun Epic par défaut n'existe pour ce ProductBacklog"
                    ));
        }

        // Conversion DTO vers Entity
        UserStory userStory = userStoryMapper.toEntity(dto);

        // Associer obligatoirement un Epic à la UserStory
        userStory.setEpic(epic);

        // Enregistrer la UserStory
        UserStory userStoryEnregistree =
                userStoryRepository.save(userStory);

        // Ajouter la UserStory à la liste de l'Epic
        epic.getUserStories().add(userStoryEnregistree);

        // Retourner le DTO
        return userStoryMapper.toDTO(userStoryEnregistree);
    }

    // Afficher toutes les UserStories
    @Transactional(readOnly = true)
    public List<UserStoryResponseDTO> afficherTous() {

        return userStoryRepository.findAll()
                .stream()
                .map(userStoryMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Afficher une UserStory par son identifiant
    @Transactional(readOnly = true)
    public UserStoryResponseDTO afficherParId(Long id) {

        UserStory userStory = userStoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "UserStory introuvable"
                ));

        return userStoryMapper.toDTO(userStory);
    }

    // Afficher toutes les UserStories d'un Epic
    @Transactional(readOnly = true)
    public List<UserStoryResponseDTO> afficherParEpic(Long epicId) {

        // Vérifier si l'Epic existe
        if (!epicRepository.existsById(epicId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Epic introuvable"
            );
        }

        return userStoryRepository.findByEpicId(epicId)
                .stream()
                .map(userStoryMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Modifier une UserStory
    public UserStoryResponseDTO modifier(
            Long id,
            UserStoryUpdateDTO dto) {

        // Rechercher la UserStory
        UserStory userStory = userStoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "UserStory introuvable"
                ));

        // Mettre à jour les informations simples
        userStoryMapper.updateEntity(dto, userStory);

        // Si un nouvel Epic est fourni, vérifier son existence
        if (dto.getEpicId() != null) {

            Epic nouvelEpic = epicRepository.findById(dto.getEpicId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Epic introuvable"
                    ));

            // Une UserStory doit rester dans le même ProductBacklog
            Long ancienBacklogId =
                    userStory.getEpic().getProductBacklog().getId();

            Long nouvelBacklogId =
                    nouvelEpic.getProductBacklog().getId();

            if (!Objects.equals(ancienBacklogId, nouvelBacklogId)) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Le nouvel Epic doit appartenir au même ProductBacklog"
                );
            }

            // Changer l'Epic de la UserStory
            userStory.setEpic(nouvelEpic);
        }

        // Enregistrer les modifications
        UserStory userStoryModifiee =
                userStoryRepository.save(userStory);

        return userStoryMapper.toDTO(userStoryModifiee);
    }

    // Supprimer une UserStory
    public void supprimer(Long id) {

        UserStory userStory = userStoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "UserStory introuvable"
                ));

        // Supprimer la UserStory
        userStoryRepository.delete(userStory);
    }
}
