
package com.exemple.gestionprojetagile.service;

import com.exemple.gestionprojetagile.dto.Utilisateur.UtilisateurRequestDTO;
import com.exemple.gestionprojetagile.dto.Utilisateur.UtilisateurUpdateDTO;
import com.exemple.gestionprojetagile.dto.Utilisateur.UtilisateurResponseDTO;

import com.exemple.gestionprojetagile.entity.Utilisateur;
import com.exemple.gestionprojetagile.mapper.UtilisateurMapper;
import com.exemple.gestionprojetagile.repository.UtilisateurRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final UtilisateurMapper utilisateurMapper;

    public UtilisateurService(UtilisateurRepository utilisateurRepository,
                              UtilisateurMapper utilisateurMapper) {
        this.utilisateurRepository = utilisateurRepository;
        this.utilisateurMapper = utilisateurMapper;
    }

    // Ajouter un utilisateur
    public UtilisateurResponseDTO ajouterUtilisateur(UtilisateurRequestDTO dto) {

        Utilisateur utilisateur = utilisateurMapper.toEntity(dto);

        Utilisateur utilisateurEnregistre = utilisateurRepository.save(utilisateur);

        return utilisateurMapper.toResponseDTO(utilisateurEnregistre);
    }

    // Afficher tous les utilisateurs
    public List<UtilisateurResponseDTO> afficherUtilisateurs() {

        return utilisateurRepository.findAll()
                .stream()
                .map(utilisateurMapper::toResponseDTO)
                .toList();
    }

    // Chercher un utilisateur par son ID
    public UtilisateurResponseDTO chercherUtilisateur(Long id) {

        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        return utilisateurMapper.toResponseDTO(utilisateur);
    }

    // Modifier un utilisateur
    public UtilisateurResponseDTO modifierUtilisateur(Long id, UtilisateurUpdateDTO dto) {

        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        utilisateurMapper.updateEntity(utilisateur, dto);

        Utilisateur utilisateurModifie = utilisateurRepository.save(utilisateur);

        return utilisateurMapper.toResponseDTO(utilisateurModifie);
    }

    // Supprimer un utilisateur
    public void supprimerUtilisateur(Long id) {

        if (!utilisateurRepository.existsById(id)) {
            throw new RuntimeException("Utilisateur introuvable");
        }

        utilisateurRepository.deleteById(id);
    }
}
