package be.thibaut.arche.dal.repositories;

import be.thibaut.arche.dl.entities.Vaccination;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface VaccinationRepository extends JpaRepository<Vaccination, Integer> {
    List<Vaccination> findByBoosterDateBetween(LocalDate start, LocalDate end);
}
