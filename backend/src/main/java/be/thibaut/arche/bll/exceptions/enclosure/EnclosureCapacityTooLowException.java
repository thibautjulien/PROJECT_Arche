package be.thibaut.arche.bll.exceptions.enclosure;

import org.springframework.http.HttpStatus;

public class EnclosureCapacityTooLowException extends EnclosureException {

    public EnclosureCapacityTooLowException(int requestedCapacity, long currentAnimals) {
        super(HttpStatus.CONFLICT,
                "Capacité demandée (" + requestedCapacity + ") inférieure au nombre d'animaux présents (" + currentAnimals + ")");
    }
}