package be.thibaut.arche.api.model.enclosure.requests;

import be.thibaut.arche.dl.entities.Enclosure;
import be.thibaut.arche.dl.enums.Climate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record EnclosureRequest(
        @NotBlank(message = "Le nom est obligatoire")
        @Size(max = 100, message = "100 caractères maximum")
        String name,

        @NotNull(message = "La capacité maximale est obligatoire")
        @Positive(message = "La capacité maximale doit être un nombre positif")
        Integer maxCapacity,

        @NotNull(message = "Le climat est obligatoire")
        Climate climate,

        @Positive(message = "La superficie doit être un nombre positif")
        Double area
) {
    public Enclosure toEnclosure() {
        Enclosure enclosure = new Enclosure();
        enclosure.setName(name.trim());
        enclosure.setMaxCapacity(maxCapacity);
        enclosure.setClimate(climate);
        enclosure.setArea(area);
        return enclosure;
    }
}
