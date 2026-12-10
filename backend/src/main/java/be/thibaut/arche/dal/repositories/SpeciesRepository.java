package be.thibaut.arche.dal.repositories;

import be.thibaut.arche.dl.entities.Species;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpeciesRepository extends JpaRepository<Species, Integer> {
    boolean existsByCommonName(String commonName);
}
