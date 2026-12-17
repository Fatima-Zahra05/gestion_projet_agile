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

    @ManyToOne
    @JoinColumn(name = "scrum_master_id")
    private Utilisateur scrumMaster;


    @OneToMany(mappedBy = "sprintBacklog")
    @Builder.Default
    private List<UserStory> userStories = new ArrayList<>();


    @OneToMany(mappedBy = "sprintBacklog")
    @Builder.Default
    private List<Task> tasks = new ArrayList<>();
}
