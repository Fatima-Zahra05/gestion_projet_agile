
package com.exemple.gestionprojetagile.repository;

import com.exemple.gestionprojetagile.entity.SprintBacklog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SprintBacklogRepository extends JpaRepository<SprintBacklog, Long> {
}
