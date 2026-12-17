
package com.exemple.gestionprojetagile.mapper;

import com.exemple.gestionprojetagile.dto.Projet.ProjetRequestDTO;
import com.exemple.gestionprojetagile.dto.Projet.ProjetResponseDTO;
import com.exemple.gestionprojetagile.entity.Projet;

import org.springframework.stereotype.Component;

@Component
public class ProjetMapper {


    public ProjetResponseDTO toResponseDTO(Projet projet) {

        ProjetResponseDTO dto = new ProjetResponseDTO();

        dto.setId(projet.getId());
        dto.setNom(projet.getNom());
        dto.setDescription(projet.getDescription());

        return dto;
    }


    public Projet toEntity(ProjetRequestDTO dto) {

        Projet projet = new Projet();

        projet.setNom(dto.getNom());
        projet.setDescription(dto.getDescription());

        return projet;
    }
}
