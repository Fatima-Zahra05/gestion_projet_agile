
package com.exemple.gestionprojetagile.repository;

import com.exemple.gestionprojetagile.entity.UserStory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserStoryRepository
        extends JpaRepository<UserStory, Long> {

    // Récupérer toutes les UserStories d'un Epic
    List<UserStory> findByEpicId(Long epicId);
}
