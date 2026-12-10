package be.thibaut.arche.dal.repositories;

import be.thibaut.arche.dl.entities.Animal;
import be.thibaut.arche.dl.entities.Enclosure;
import be.thibaut.arche.dl.entities.Species;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnimalRepository extends JpaRepository<Animal, Integer> {
    long countByEnclosure(Enclosure enclosure);

    List<Animal> findByEnclosure(Enclosure enclosure);

    List<Animal> findBySpecies(Species species);
}
