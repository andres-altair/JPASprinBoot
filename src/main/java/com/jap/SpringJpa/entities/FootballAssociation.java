package com.jap.SpringJpa.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Table(name = "football_association")
public class FootballAssociation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long  id;
    @Column(nullable = false, unique = true, length = 100)
    private String name;
    private String country;
    private String ceo;
    @OneToMany(targetEntity = Club.class , fetch = FetchType.LAZY, mappedBy = "footballAssociation")
    private List<FootballAssociation> footballAssociations;
}