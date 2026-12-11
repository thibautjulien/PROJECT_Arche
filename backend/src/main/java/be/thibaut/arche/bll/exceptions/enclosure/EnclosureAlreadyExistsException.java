package be.thibaut.arche.bll.exceptions.enclosure;

import org.springframework.http.HttpStatus;

public class EnclosureAlreadyExistsException extends EnclosureException {
    public EnclosureAlreadyExistsException(String name) {
        super(HttpStatus.CONFLICT, "Un enclos porte déjà ce nom : " + name);
    }
}
