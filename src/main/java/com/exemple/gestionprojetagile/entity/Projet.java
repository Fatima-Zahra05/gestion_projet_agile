package com.exemple.gestionprojetagile.entity;

// Importation des annotations JPA
import jakarta.persistence.*;

// Importation de Lombok
import lombok.Getter;
import lombok.Setter;

// Importation de List
import java.util.List;

@Entity // Indique que cette classe représente une table dans la base de données
@Getter // Génère automatiquement les getters
@Setter // Génère automatiquement les setters
public class Projet {

    @Id // Clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Génération automatique de l'identifiant
    private Long id;

    private String nom; // Nom du projet

    private String description; // Description du projet

    // Relation ManyToMany avec Utilisateur
    // Un projet peut avoir plusieurs utilisateurs
    // Un utilisateur peut participer à plusieurs projets
    @ManyToMany
    @JoinTable(
            name = "projet_utilisateur",
            joinColumns = @JoinColumn(name = "projet_id"),
            inverseJoinColumns = @JoinColumn(name = "utilisateur_id")
    )
    private List<Utilisateur> utilisateurs;

    // Relation OneToOne avec ProductBacklog
    // Chaque projet possède un seul ProductBacklog
    @OneToOne
    @JoinColumn(name = "product_backlog_id", unique = true)
    private ProductBacklog productBacklog;

    // Constructeur sans paramètres obligatoire pour JPA
    public Projet() {
    }
}