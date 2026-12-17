
package com.exemple.gestionprojetagile.mapper;

import com.exemple.gestionprojetagile.entity.UserStory;
import com.exemple.gestionprojetagile.dto.userstory.*;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserStoryMapper {

    // Conversion DTO vers Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "epic", ignore = true)
    UserStory toEntity(UserStoryRequestDTO dto);

    // Conversion Entity vers DTO
    @Mapping(source = "epic.id", target = "epicId")
    @Mapping(source = "epic.titre", target = "epicTitre")
    UserStoryResponseDTO toDTO(UserStory entity);

    // Mise à jour d'une UserStory existante
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "epic", ignore = true)
    void updateEntity(
            UserStoryUpdateDTO dto,
            @MappingTarget UserStory entity
    );
}
