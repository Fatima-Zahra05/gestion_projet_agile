
package com.exemple.gestionprojetagile.mapper;

import com.exemple.gestionprojetagile.entity.Epic;
import com.exemple.gestionprojetagile.dto.epic.*;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface EpicMapper {

    // Conversion DTO vers Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "productBacklog", ignore = true)
    @Mapping(target = "userStories", ignore = true)
    Epic toEntity(EpicRequestDTO dto);

    // Conversion Entity vers DTO
    @Mapping(source = "productBacklog.id", target = "productBacklogId")
    @Mapping(
            target = "nombreUserStories",
            expression = "java(entity.getUserStories() == null ? 0 : entity.getUserStories().size())"
    )
    EpicResponseDTO toDTO(Epic entity);

    // Mise à jour d'un Epic existant
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "productBacklog", ignore = true)
    @Mapping(target = "userStories", ignore = true)
    void updateEntity(
            EpicUpdateDTO dto,
            @MappingTarget Epic entity
    );
}