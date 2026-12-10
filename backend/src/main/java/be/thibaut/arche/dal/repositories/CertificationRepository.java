package be.thibaut.arche.dal.repositories;

import be.thibaut.arche.dl.entities.Certification;
import be.thibaut.arche.dl.entities.Species;
import be.thibaut.arche.dl.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CertificationRepository extends JpaRepository<Certification, Integer> {
    List<Certification> findByUser(User user);

    boolean existsByUserAndSpecies(User user, Species species);
}
