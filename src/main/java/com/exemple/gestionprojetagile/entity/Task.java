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

    // Le statut utilise notre Enum EtatTask
    @Enumerated(EnumType.STRING)
    private EtatTask statut;

    // Plusieurs Tasks peuvent être liées à une UserStory
    @ManyToOne
    @JoinColumn(name = "user_story_id")
    private UserStory userStory;

    // Plusieurs Tasks peuvent appartenir à un SprintBacklog
    @ManyToOne
    @JoinColumn(name = "sprint_backlog_id")
    private SprintBacklog sprintBacklog;

    // Le développeur est un Utilisateur ayant le rôle DEVELOPPEUR
    @ManyToOne
    @JoinColumn(name = "developpeur_id")
    private Utilisateur developpeur;
}