
package com.exemple.gestionprojetagile.repository;

import com.exemple.gestionprojetagile.entity.Epic;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EpicRepository extends JpaRepository<Epic, Long> {

    // Récupérer tous les Epics d'un ProductBacklog
    List<Epic> findByProductBacklogId(Long productBacklogId);

    // Rechercher l'Epic par défaut d'un ProductBacklog
    Optional<Epic> findByProductBacklogIdAndEstParDefautTrue(
            Long productBacklogId
    );

    // Vérifier si un Epic par défaut existe déjà
    boolean existsByProductBacklogIdAndEstParDefautTrue(
            Long productBacklogId
    );
}