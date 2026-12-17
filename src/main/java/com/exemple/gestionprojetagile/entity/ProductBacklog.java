
package com.exemple.gestionprojetagile.entity;

import jakarta.persistence.*;
import java.util.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductBacklog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    // Chaque ProductBacklog appartient à un seul projet
    @OneToOne(mappedBy = "productBacklog")
    private Projet projet;


    // Un ProductBacklog peut contenir plusieurs Epics
    @OneToMany(mappedBy = "productBacklog")
    @Builder.Default
    private List<Epic> epics = new ArrayList<>();
}
