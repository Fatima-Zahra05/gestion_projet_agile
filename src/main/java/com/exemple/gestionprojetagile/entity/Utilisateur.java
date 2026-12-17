package com.exemple.gestionprojetagile.entity;

import com.exemple.gestionprojetagile.enums.Role;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    private String prenom;

    private String email;

    private String motDePasse;

    @Enumerated(EnumType.STRING)
    private Role role;

    // Un utilisateur peut participer à plusieurs projets
    @ManyToMany(mappedBy = "utilisateurs")
    private List<Projet> projets = new ArrayList<>();

    // Un Scrum Master peut gérer plusieurs SprintBacklogs
    @OneToMany(mappedBy = "scrumMaster")
    private List<SprintBacklog> sprintBacklogs = new ArrayList<>();

    // Un développeur peut réaliser plusieurs Tasks
    @OneToMany(mappedBy = "developpeur")
    private List<Task> tasks = new ArrayList<>();

    // Constructeur vide obligatoire pour JPA
    public Utilisateur() {
    }
}