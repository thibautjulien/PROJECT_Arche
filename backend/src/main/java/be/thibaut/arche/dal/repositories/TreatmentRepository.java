package be.thibaut.arche.dal.repositories;

import be.thibaut.arche.dl.entities.Treatment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TreatmentRepository extends JpaRepository<Treatment, Integer> {
}
