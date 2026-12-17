package com.exemple.gestionprojetagile.entity;

import jakarta.persistence.*;
import java.util.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Epic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;

    private String description;


    @ManyToOne
    @JoinColumn(name = "product_backlog_id")
    private ProductBacklog productBacklog;

    @OneToMany(mappedBy = "epic")
    @Builder.Default
    private List<UserStory> userStories = new ArrayList<>();
}
