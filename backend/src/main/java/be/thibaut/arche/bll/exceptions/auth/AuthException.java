package be.thibaut.arche.bll.exceptions.auth;

import be.thibaut.arche.bll.exceptions.ArcheException;
import org.springframework.http.HttpStatus;

public abstract class AuthException extends ArcheException {

    public AuthException(HttpStatus status, Object body) {
        super(status, body, "auth");
    }
}