
package com.exemple.gestionprojetagile.repository;

import com.exemple.gestionprojetagile.entity.UserStory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserStoryRepository extends JpaRepository<UserStory, Long> {

}
