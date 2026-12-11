package be.thibaut.arche.bll.services.impls;

import be.thibaut.arche.bll.exceptions.species.InvalidCompatibilityException;
import be.thibaut.arche.bll.exceptions.species.SpeciesAlreadyExistsException;
import be.thibaut.arche.bll.exceptions.species.SpeciesNotFoundException;
import be.thibaut.arche.bll.services.SpeciesService;
import be.thibaut.arche.dal.repositories.SpeciesRepository;
import be.thibaut.arche.dl.entities.Species;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SpeciesServiceImpl implements SpeciesService {

    private final SpeciesRepository speciesRepository;

    @Override
    public List<Species> findAll() {
        return speciesRepository.findAll();
    }

    @Override
    public Species findById(Integer id) {
        return speciesRepository.findById(id)
                .orElseThrow(() -> new SpeciesNotFoundException(id));
    }

    @Override
    public Species create(Species species) {
        if (speciesRepository.existsByCommonName(species.getCommonName())) {
            throw new SpeciesAlreadyExistsException(species.getCommonName());
        }
        return speciesRepository.save(species);
    }

    @Override
    @Transactional
    public Species update(Integer id, Species data) {
        Species species = findById(id);

        boolean nameChanged = !species.getCommonName().equals(data.getCommonName());
        if (nameChanged && speciesRepository.existsByCommonName(data.getCommonName())) {
            throw new SpeciesAlreadyExistsException(data.getCommonName());
        }

        species.setCommonName(data.getCommonName());
        species.setScientificName(data.getScientificName());
        species.setDiet(data.getDiet());
        species.setDangerous(data.isDangerous());
        species.setClimate(data.getClimate());

        return speciesRepository.save(species);
    }

    @Override
    @Transactional
    public Species addCompatibility(Integer speciesId, Integer otherSpeciesId) {
        if (speciesId.equals(otherSpeciesId)) {
            throw new InvalidCompatibilityException("Une espèce est toujours compatible avec elle-même");
        }

        Species species = findById(speciesId);
        Species other = findById(otherSpeciesId);

        // La compatibilité marche dans les deux sens : on enregistre les deux
        species.getCompatibleSpecies().add(other);
        other.getCompatibleSpecies().add(species);

        speciesRepository.save(other);
        return speciesRepository.save(species);
    }

    @Override
    @Transactional
    public Species removeCompatibility(Integer speciesId, Integer otherSpeciesId) {
        Species species = findById(speciesId);
        Species other = findById(otherSpeciesId);

        species.getCompatibleSpecies().remove(other);
        other.getCompatibleSpecies().remove(species);

        speciesRepository.save(other);
        return speciesRepository.save(species);
    }
}