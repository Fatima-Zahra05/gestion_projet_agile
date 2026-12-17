package com.exemple.gestionprojetagile.mapper;



import com.exemple.gestionprojetagile.entity.ProductBacklog;


import com.exemple.gestionprojetagile.dto.productbacklog.ProductBacklogRequestDTO;
import com.exemple.gestionprojetagile.dto.productbacklog.ProductBacklogResponseDTO;
import com.exemple.gestionprojetagile.dto.productbacklog.ProductBacklogUpdateDTO;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductBacklogMapper {

    // Conversion du DTO de création vers l'entité
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "projet", ignore = true)
    @Mapping(target = "epics", ignore = true)
    ProductBacklog toEntity(ProductBacklogRequestDTO dto);

    // Conversion de l'entité vers le DTO de réponse
    @Mapping(source = "projet.id", target = "projetId")
    @Mapping(
            target = "nombreEpics",
            expression = "java(entity.getEpics() == null ? 0 : entity.getEpics().size())"
    )
    ProductBacklogResponseDTO toDTO(ProductBacklog entity);

    // Modification d'une entité existante
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "projet", ignore = true)
    @Mapping(target = "epics", ignore = true)
    void updateEntity(
            ProductBacklogUpdateDTO dto,
            @MappingTarget ProductBacklog entity
    );
}