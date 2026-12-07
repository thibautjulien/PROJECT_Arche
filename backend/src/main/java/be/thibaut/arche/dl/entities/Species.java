package be.thibaut.arche.dl.entities;

import be.thibaut.arche.dl.enums.Climate;
import be.thibaut.arche.dl.enums.Diet;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "species")
@Getter @Setter @NoArgsConstructor
public class Species {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 100)
    private String commonName;

    @Column(length = 150)
    private String scientificName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Diet diet;

    @Column(nullable = false)
    private boolean dangerous;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Climate climate;

    @ManyToMany
    @JoinTable(
            name = "species_compatibility",
            joinColumns = @JoinColumn(name = "species_a_id"),
            inverseJoinColumns = @JoinColumn(name = "species_b_id")
    )
    private Set<Species> compatibleSpecies = new HashSet<>();
}