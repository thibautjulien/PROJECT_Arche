package be.thibaut.arche.api.model.species.responses;

import be.thibaut.arche.dl.entities.Species;

import java.util.List;

public record SpeciesResponse(
        Integer id,
        String commonName,
        String scientificName,
        String diet,
        boolean dangerous,
        String climate,
        List<String> compatibleSpecies
) {
    public static SpeciesResponse fromSpecies(Species species) {
        return new SpeciesResponse(
                species.getId(),
                species.getCommonName(),
                species.getScientificName(),
                species.getDiet().name(),
                species.isDangerous(),
                species.getClimate() != null ? species.getClimate().name() : null,
                species.getCompatibleSpecies().stream()
                        .map(Species::getCommonName)
                        .sorted()
                        .toList()
        );
    }
}