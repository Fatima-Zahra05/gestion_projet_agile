
package com.exemple.gestionprojetagile.repository;

import com.exemple.gestionprojetagile.entity.Epic;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EpicRepository extends JpaRepository<Epic, Long> {

}
