
package com.exemple.gestionprojetagile.dto.Task;

import com.exemple.gestionprojetagile.enums.EtatTask;
import lombok.Data;

@Data
public class TaskRequestDTO {

    private String titre;

    private String description;

    private EtatTask statut;

    private Long userStoryId;

    private Long sprintBacklogId;

    private Long developpeurId;
}
