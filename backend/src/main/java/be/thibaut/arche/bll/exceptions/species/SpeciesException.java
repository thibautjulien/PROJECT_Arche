package be.thibaut.arche.bll.exceptions.species;

import be.thibaut.arche.bll.exceptions.ArcheException;
import org.springframework.http.HttpStatus;

public abstract class SpeciesException extends ArcheException {

    public SpeciesException(HttpStatus status, Object body) {
        super(status, body, "species");
    }
}