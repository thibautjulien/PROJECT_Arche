package be.thibaut.arche.dal.repositories;

import be.thibaut.arche.dl.entities.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultationRepository extends JpaRepository<Consultation, Integer> {
}
