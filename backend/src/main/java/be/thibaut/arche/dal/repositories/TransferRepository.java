package be.thibaut.arche.dal.repositories;

import be.thibaut.arche.dl.entities.Animal;
import be.thibaut.arche.dl.entities.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransferRepository extends JpaRepository<Transfer, Integer> {
    List<Transfer> findByAnimalOrderByDateDesc(Animal animal);
}

