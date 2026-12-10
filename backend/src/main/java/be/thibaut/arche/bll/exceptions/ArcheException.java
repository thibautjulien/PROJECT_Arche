package be.thibaut.arche.bll.exceptions;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.springframework.http.HttpStatus;

@EqualsAndHashCode(callSuper = false) @ToString
public abstract class ArcheException extends RuntimeException {

    @Getter
    private String section;

    @Getter
    private final HttpStatus status;

    @Getter
    private final Object body;

    public ArcheException(HttpStatus status, Object body, String section) {
        super(String.valueOf(body));
        this.status = status;
        this.body = body;
        this.section = section;
    }
}

