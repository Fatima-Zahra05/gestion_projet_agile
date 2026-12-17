
package com.exemple.gestionprojetagile.repository;

// Importation de l'entité
import com.exemple.gestionprojetagile.entity.ProductBacklog;

// Importation de Spring Data JPA
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Importation de Optional
import java.util.Optional;

@Repository
public interface ProductBacklogRepository
        extends JpaRepository<ProductBacklog, Long> {

    // Recherche d'un ProductBacklog à partir de l'identifiant du projet
    Optional<ProductBacklog> findByProjetId(Long projetId);
}
