package be.thibaut.arche.api.model.enclosure.responses;

import be.thibaut.arche.dl.entities.Enclosure;

public record EnclosureResponse(
        String name,
        Integer maxCapacity,
        String climate,
        Double area
) {
    public static EnclosureResponse fromEnclosure(Enclosure enclosure) {
        return new EnclosureResponse(
                enclosure.getName(),
                enclosure.getMaxCapacity(),
                enclosure.getClimate() != null ? enclosure.getClimate().name() : null,
                enclosure.getArea()
        );
    }
}
