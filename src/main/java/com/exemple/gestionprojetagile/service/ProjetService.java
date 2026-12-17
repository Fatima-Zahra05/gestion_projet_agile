
package com.exemple.gestionprojetagile.service;

import com.exemple.gestionprojetagile.dto.Projet.ProjetRequestDTO;
import com.exemple.gestionprojetagile.dto.Projet.ProjetUpdateDTO;
import com.exemple.gestionprojetagile.dto.Projet.ProjetResponseDTO;
import com.exemple.gestionprojetagile.entity.Projet;
import com.exemple.gestionprojetagile.mapper.ProjetMapper;
import com.exemple.gestionprojetagile.repository.ProjetRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProjetService {

    private final ProjetRepository projetRepository;
    private final ProjetMapper projetMapper;

    public ProjetService(ProjetRepository projetRepository,
                         ProjetMapper projetMapper) {
        this.projetRepository = projetRepository;
        this.projetMapper = projetMapper;
    }

    // Ajouter un projet
    public ProjetResponseDTO ajouterProjet(ProjetRequestDTO dto) {
        Projet projet = projetMapper.toEntity(dto);
        Projet projetEnregistre = projetRepository.save(projet);
        return projetMapper.toResponseDTO(projetEnregistre);
    }

    // Afficher tous les projets
    public List<ProjetResponseDTO> afficherProjets() {
        return projetRepository.findAll()
                .stream()
                .map(projetMapper::toResponseDTO)
                .toList();
    }

    // Chercher un projet par son ID
    public ProjetResponseDTO chercherProjet(Long id) {
        Projet projet = projetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Projet introuvable"));

        return projetMapper.toResponseDTO(projet);
    }

    // Modifier un projet
    public ProjetResponseDTO modifierProjet(Long id, ProjetUpdateDTO dto) {
        Projet projet = projetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Projet introuvable"));

        projet.setNom(dto.getNom());
        projet.setDescription(dto.getDescription());

        Projet projetModifie = projetRepository.save(projet);

        return projetMapper.toResponseDTO(projetModifie);
    }

    // Supprimer un projet
    public void supprimerProjet(Long id) {
        if (!projetRepository.existsById(id)) {
            throw new RuntimeException("Projet introuvable");
        }

        projetRepository.deleteById(id);
    }
}
