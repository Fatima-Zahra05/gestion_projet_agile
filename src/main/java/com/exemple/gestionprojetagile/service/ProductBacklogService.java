
package com.exemple.gestionprojetagile.service;

import com.exemple.gestionprojetagile.dto.productbacklog.ProductBacklogRequestDTO;
import com.exemple.gestionprojetagile.dto.productbacklog.ProductBacklogResponseDTO;
import com.exemple.gestionprojetagile.dto.productbacklog.ProductBacklogUpdateDTO;
import com.exemple.gestionprojetagile.entity.Epic;
import com.exemple.gestionprojetagile.entity.ProductBacklog;
import com.exemple.gestionprojetagile.entity.Projet;
import com.exemple.gestionprojetagile.mapper.ProductBacklogMapper;
import com.exemple.gestionprojetagile.repository.EpicRepository;
import com.exemple.gestionprojetagile.repository.ProductBacklogRepository;
import com.exemple.gestionprojetagile.repository.ProjetRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class ProductBacklogService {


    private final ProductBacklogRepository productBacklogRepository;
    private final ProjetRepository projetRepository;
    private final EpicRepository epicRepository;
    private final ProductBacklogMapper productBacklogMapper;

    // Injection des dépendances par constructeur
    public ProductBacklogService(
            ProductBacklogRepository productBacklogRepository,
            ProjetRepository projetRepository,
            EpicRepository epicRepository,
            ProductBacklogMapper productBacklogMapper) {

        this.productBacklogRepository = productBacklogRepository;
        this.projetRepository = projetRepository;
        this.epicRepository = epicRepository;
        this.productBacklogMapper = productBacklogMapper;
    }


    public ProductBacklogResponseDTO creer(ProductBacklogRequestDTO dto) {

        // Vérifier si le projet existe
        Projet projet = projetRepository.findById(dto.getProjetId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Projet introuvable"
                ));

        if (productBacklogRepository.findByProjetId(dto.getProjetId()).isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Ce projet possède déjà un ProductBacklog"
            );
        }

        ProductBacklog backlog = productBacklogMapper.toEntity(dto);

        // Association du ProductBacklog au projet
        backlog.setProjet(projet);


        ProductBacklog backlogEnregistre =
                productBacklogRepository.save(backlog);

        projet.setProductBacklog(backlogEnregistre);

        projetRepository.save(projet);

        // Création automatique de l'Epic par défaut
        Epic epicParDefaut = Epic.builder()
                .titre("Sans Epic")
                .description("Epic par défaut pour les User Stories sans Epic spécifique")
                .estParDefaut(true)
                .productBacklog(backlogEnregistre)
                .build();

        Epic epicEnregistre = epicRepository.save(epicParDefaut);

        backlogEnregistre.getEpics().add(epicEnregistre);

        return productBacklogMapper.toDTO(backlogEnregistre);
    }

    @Transactional(readOnly = true)
    public List<ProductBacklogResponseDTO> afficherTous() {

        return productBacklogRepository.findAll()
                .stream()
                .map(productBacklogMapper::toDTO)
                .toList();
    }

    // 3. Afficher un ProductBacklog par son identifiant
    @Transactional(readOnly = true)
    public ProductBacklogResponseDTO afficherParId(Long id) {

        ProductBacklog backlog = productBacklogRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "ProductBacklog introuvable"
                ));

        return productBacklogMapper.toDTO(backlog);
    }

    // 4. Modifier un ProductBacklog
    public ProductBacklogResponseDTO modifier(
            Long id,
            ProductBacklogUpdateDTO dto) {

        // Rechercher le ProductBacklog
        ProductBacklog backlog = productBacklogRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "ProductBacklog introuvable"
                ));

        // Modifier les informations du ProductBacklog
        productBacklogMapper.updateEntity(dto, backlog);

        // Enregistrer les modifications
        ProductBacklog backlogModifie =
                productBacklogRepository.save(backlog);

        return productBacklogMapper.toDTO(backlogModifie);
    }

    // 5. Supprimer un ProductBacklog
    public void supprimer(Long id) {

        // Rechercher le ProductBacklog
        ProductBacklog backlog = productBacklogRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "ProductBacklog introuvable"
                ));

        // Récupérer les Epics associés au ProductBacklog
        List<Epic> epics =
                epicRepository.findByProductBacklogId(id);

        // Vérifier si un Epic contient des User Stories
        boolean contientUserStories = epics.stream()
                .anyMatch(epic ->
                        epic.getUserStories() != null
                                && !epic.getUserStories().isEmpty()
                );

        // Empêcher la suppression si des User Stories existent
        if (contientUserStories) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Impossible de supprimer ce ProductBacklog : il contient des User Stories"
            );
        }

        // Récupérer le projet associé
        Projet projet = backlog.getProjet();

        // Libérer la relation OneToOne côté propriétaire
        if (projet != null) {
            projet.setProductBacklog(null);
            projetRepository.save(projet);
        }

        // Supprimer les Epics associés
        epicRepository.deleteAll(epics);

        // Supprimer le ProductBacklog
        productBacklogRepository.delete(backlog);
    }
}
