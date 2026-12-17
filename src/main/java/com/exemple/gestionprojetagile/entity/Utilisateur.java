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


    @ManyToMany(mappedBy = "utilisateurs")
    private List<Projet> projets = new ArrayList<>();


    @OneToMany(mappedBy = "scrumMaster")
    private List<SprintBacklog> sprintBacklogs = new ArrayList<>();

    @OneToMany(mappedBy = "developpeur")
    private List<Task> tasks = new ArrayList<>();


    public Utilisateur() {
    }
}
