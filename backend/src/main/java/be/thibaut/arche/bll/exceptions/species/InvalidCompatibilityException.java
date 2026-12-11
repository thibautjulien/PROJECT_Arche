package be.thibaut.arche.bll.exceptions.species;

import org.springframework.http.HttpStatus;

public class InvalidCompatibilityException extends SpeciesException {

    public InvalidCompatibilityException(String message) {
        super(HttpStatus.BAD_REQUEST, message);
    }
}