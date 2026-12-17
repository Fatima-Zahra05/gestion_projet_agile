
package com.exemple.gestionprojetagile.mapper;

import com.exemple.gestionprojetagile.dto.Projet.ProjetRequestDTO;
import com.exemple.gestionprojetagile.dto.Projet.ProjetResponseDTO;
import com.exemple.gestionprojetagile.entity.Projet;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProjetMapper {

    // Convertir une entité Projet en ProjetResponseDTO
    ProjetResponseDTO toResponseDTO(Projet projet);

    // Convertir un ProjetRequestDTO en entité Projet
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "utilisateurs", ignore = true)
    @Mapping(target = "productBacklog", ignore = true)
    Projet toEntity(ProjetRequestDTO dto);
}
