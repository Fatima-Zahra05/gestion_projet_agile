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

    @OneToOne(mappedBy = "productBacklog")
    private Projet projet;

    @OneToMany(mappedBy = "productBacklog")
    @Builder.Default
    private List<Epic> epics = new ArrayList<>();
}
