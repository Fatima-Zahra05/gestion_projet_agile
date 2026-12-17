
package com.exemple.gestionprojetagile.repository;

// Importation de l'entité Projet
import com.exemple.gestionprojetagile.entity.Projet;

// Importation de Spring Data JPA
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjetRepository extends JpaRepository<Projet, Long> {

}
