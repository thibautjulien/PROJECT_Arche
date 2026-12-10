package be.thibaut.arche.dal.repositories;

import be.thibaut.arche.dl.entities.Enclosure;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnclosureRepository extends JpaRepository<Enclosure, Integer> {
    boolean existsByName(String name);
}
