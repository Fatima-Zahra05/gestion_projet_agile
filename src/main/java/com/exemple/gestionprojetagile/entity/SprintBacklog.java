package com.exemple.gestionprojetagile.entity;

import jakarta.persistence.*;
import java.util.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SprintBacklog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    // Le Scrum Master est un Utilisateur ayant le rôle SCRUM_MASTER
    @ManyToOne
    @JoinColumn(name = "scrum_master_id")
    private Utilisateur scrumMaster;

    // Un SprintBacklog peut contenir plusieurs UserStories
    @OneToMany(mappedBy = "sprintBacklog")
    @Builder.Default
    private List<UserStory> userStories = new ArrayList<>();

    // Un SprintBacklog peut contenir plusieurs Tasks
    @OneToMany(mappedBy = "sprintBacklog")
    @Builder.Default
    private List<Task> tasks = new ArrayList<>();
}