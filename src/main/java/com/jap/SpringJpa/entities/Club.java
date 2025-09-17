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
@Table(name = "clubs")
public class Club {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long  id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @OneToOne(targetEntity = Coach.class,cascade = CascadeType.PERSIST)
    @JoinColumn(name = "coach_id", referencedColumnName = "id")
    private Coach coach;

    @OneToMany(targetEntity =  Player.class,fetch = FetchType.LAZY,mappedBy = "club" )
    private List<Player> players;

    @ManyToOne( targetEntity =FootballAssociation.class, fetch = FetchType.LAZY)
    @JoinColumn(name = "football_association_id")
    private FootballAssociation footballAssociation;

    @ManyToMany( targetEntity = Competition.class , fetch = FetchType.LAZY)
    @JoinTable(name = "club_competition", joinColumns = @JoinColumn(name = "club_id"),inverseJoinColumns = @JoinColumn(name = "competition_id"))
    private  List<Competition> competitions;
}
