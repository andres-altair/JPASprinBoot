package com.jap.SpringJpa.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Table(name = "players")
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long  id;
    private String name;
    private String lastName;
    private String nationality;
    private int age;
    private String position;
    @ManyToOne(targetEntity = Club.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "club_id")
    private Club club;

}