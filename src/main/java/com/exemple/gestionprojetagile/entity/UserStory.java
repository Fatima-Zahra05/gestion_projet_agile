
package com.exemple.gestionprojetagile.entity;

import jakarta.persistence.*;
import lombok.*;
import com.exemple.gestionprojetagile.enums.EtatUserStory;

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

    @Column(columnDefinition = "TEXT")
    private String description;

    private String priorite;

    @Enumerated(EnumType.STRING)
    private EtatUserStory etat;

    // Relation ManyToOne avec Epic
    // Chaque User Story appartient obligatoirement à un Epic
    @ManyToOne(optional = false)
    @JoinColumn(name = "epic_id", nullable = false)
    private Epic epic;
}
