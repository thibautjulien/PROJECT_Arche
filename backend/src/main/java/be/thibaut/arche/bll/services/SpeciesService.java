package be.thibaut.arche.bll.services;

import be.thibaut.arche.dl.entities.Species;

import java.util.List;

public interface SpeciesService {

    List<Species> findAll();

    Species findById(Integer id);

    Species create(Species species);

    Species update(Integer id, Species species);

    Species addCompatibility(Integer speciesId, Integer otherSpeciesId);

    Species removeCompatibility(Integer speciesId, Integer otherSpeciesId);
}