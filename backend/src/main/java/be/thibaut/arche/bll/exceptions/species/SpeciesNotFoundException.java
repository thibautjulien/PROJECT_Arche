package be.thibaut.arche.bll.exceptions.species;

import org.springframework.http.HttpStatus;

public class SpeciesNotFoundException extends SpeciesException {

    public SpeciesNotFoundException(Integer id) {
        super(HttpStatus.NOT_FOUND, "Espèce introuvable : " + id);
    }
}