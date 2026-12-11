package be.thibaut.arche.api.model.species.requests;

import be.thibaut.arche.dl.entities.Species;
import be.thibaut.arche.dl.enums.Climate;
import be.thibaut.arche.dl.enums.Diet;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SpeciesRequest(
        @NotBlank(message = "Le nom commun est obligatoire")
        @Size(max = 100, message = "100 caractères maximum")
        String commonName,

        @Size(max = 150, message = "150 caractères maximum")
        String scientificName,

        @NotNull(message = "Le régime alimentaire est obligatoire")
        Diet diet,

        boolean dangerous,

        Climate climate
) {
    public Species toSpecies() {
        Species species = new Species();
        species.setCommonName(commonName.trim());
        species.setScientificName(scientificName);
        species.setDiet(diet);
        species.setDangerous(dangerous);
        species.setClimate(climate);
        return species;
    }
}