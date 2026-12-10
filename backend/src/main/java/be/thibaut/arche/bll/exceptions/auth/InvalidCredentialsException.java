package be.thibaut.arche.bll.exceptions.auth;

import org.springframework.http.HttpStatus;

public class InvalidCredentialsException extends AuthException {

    public InvalidCredentialsException() {
        super(HttpStatus.UNAUTHORIZED, "Email ou mot de passe incorrect");
    }
}