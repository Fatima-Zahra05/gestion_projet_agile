package com.exemple.gestionprojetagile.entity;

import com.exemple.gestionprojetagile.enums.EtatUserStory;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserStory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String description;
    private String priorite;
    @Enumerated(EnumType.STRING)
    private EtatUserStory statut;
    @ManyToOne
    @JoinColumn(name = "product_backlog_id")
    private  ProductBacklog productBacklog;

    @ManyToOne
    @JoinColumn(name = "epic_id", nullable = false)
    private Epic epic;
    @ManyToOne
    @JoinColumn(name = "sprint_backlog_id")
    private SprintBacklog sprintBacklog;

    public void changerStatut( EtatUserStory nouveauStatut) {
        this.statut = nouveauStatut;
    }

    public void changerPriorite(String nouvellePriorite) {
        this.priorite = nouvellePriorite;
    }
}