package be.thibaut.arche.bll.exceptions.enclosure;

import be.thibaut.arche.bll.exceptions.ArcheException;
import org.springframework.http.HttpStatus;

public abstract class EnclosureException extends ArcheException {
    public EnclosureException(HttpStatus status, Object body) {
        super(status, body, "enclosure");
    }
}
