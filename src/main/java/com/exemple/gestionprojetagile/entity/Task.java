package com.exemple.gestionprojetagile.entity;

import jakarta.persistence.*;
import lombok.*;

import com.exemple.gestionprojetagile.enums.EtatTask;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;

    private String description;


    @Enumerated(EnumType.STRING)
    private EtatTask statut;


    @ManyToOne
    @JoinColumn(name = "user_story_id")
    private UserStory userStory;


    @ManyToOne
    @JoinColumn(name = "sprint_backlog_id")
    private SprintBacklog sprintBacklog;


    @ManyToOne
    @JoinColumn(name = "developpeur_id")
    private Utilisateur developpeur;
}
