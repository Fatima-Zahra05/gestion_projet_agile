
package com.exemple.gestionprojetagile.entity;

// Importation des annotations JPA
import jakarta.persistence.*;

// Importation des collections
import java.util.*;

// Importation de Lombok
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Epic {

    // Identifiant unique de l'Epic
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Titre de l'Epic
    private String titre;

    // Description de l'Epic
    private String description;

    // Indique si cet Epic est l'Epic par défaut
    // true : Epic par défaut
    // false : Epic ordinaire
    @Builder.Default
    private boolean estParDefaut = false;

    // Relation ManyToOne avec ProductBacklog
    // Plusieurs Epics peuvent appartenir à un seul ProductBacklog
    @ManyToOne
    @JoinColumn(name = "product_backlog_id")
    private ProductBacklog productBacklog;

    // Relation OneToMany avec UserStory
    // Un Epic peut contenir plusieurs UserStories
    @OneToMany(mappedBy = "epic")
    @Builder.Default
    private List<UserStory> userStories = new ArrayList<>();
}
