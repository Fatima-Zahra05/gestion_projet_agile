
package com.exemple.gestionprojetagile.repository;

import com.exemple.gestionprojetagile.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
}
