package be.thibaut.arche.bll.services.impls;

import be.thibaut.arche.bll.exceptions.enclosure.EnclosureAlreadyExistsException;
import be.thibaut.arche.bll.exceptions.enclosure.EnclosureCapacityTooLowException;
import be.thibaut.arche.bll.exceptions.enclosure.EnclosureNotFoundException;
import be.thibaut.arche.bll.services.EnclosureService;
import be.thibaut.arche.dal.repositories.AnimalRepository;
import be.thibaut.arche.dal.repositories.EnclosureRepository;
import be.thibaut.arche.dl.entities.Enclosure;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnclosureServiceImpl implements EnclosureService {

    private final EnclosureRepository enclosureRepository;
    private final AnimalRepository animalRepository;

    @Override
    public List<Enclosure> findAll() { return enclosureRepository.findAll();}

    @Override
    public Enclosure findById(Integer id) {
        return enclosureRepository.findById(id)
                .orElseThrow(() -> new EnclosureNotFoundException(id));
    }

    @Override
    public Enclosure create(Enclosure enclosure) {
        if (enclosureRepository.existsByName(enclosure.getName())) {
            throw new EnclosureAlreadyExistsException(enclosure.getName());
        }
        return enclosureRepository.save(enclosure);
    }

    @Override
    @Transactional
    public Enclosure update(Integer id, Enclosure data) {
        Enclosure enclosure = findById(id);

        boolean nameChanged = !enclosure.getName().equals(data.getName());
        if (nameChanged && enclosureRepository.existsByName(data.getName())) {
            throw new EnclosureAlreadyExistsException(data.getName());
        }

        long animalCount = animalRepository.countByEnclosure(enclosure);
        if (data.getMaxCapacity() < animalCount) {
            throw new EnclosureCapacityTooLowException(data.getMaxCapacity(), animalCount);
        }

        enclosure.setName(data.getName());
        enclosure.setMaxCapacity(data.getMaxCapacity());
        enclosure.setClimate(data.getClimate());
        enclosure.setArea(data.getArea());

        return enclosureRepository.save(enclosure);
    }
}
