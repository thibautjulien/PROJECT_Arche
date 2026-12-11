package be.thibaut.arche.bll.exceptions.species;

import org.springframework.http.HttpStatus;

public class SpeciesAlreadyExistsException extends SpeciesException {

    public SpeciesAlreadyExistsException(String commonName) {
        super(HttpStatus.CONFLICT, "Une espèce porte déjà ce nom : " + commonName);
    }
}