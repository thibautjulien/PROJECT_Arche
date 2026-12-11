package be.thibaut.arche.bll.exceptions.enclosure;

import org.springframework.http.HttpStatus;

public class EnclosureNotFoundException extends EnclosureException {
    public EnclosureNotFoundException(Integer id) {
        super(HttpStatus.NOT_FOUND, "Enclos introuvable : "  + id);
    }
}
