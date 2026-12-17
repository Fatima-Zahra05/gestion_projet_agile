
package com.exemple.gestionprojetagile.repository;

import com.exemple.gestionprojetagile.entity.Projet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjetRepository extends JpaRepository<Projet, Long> {

}
