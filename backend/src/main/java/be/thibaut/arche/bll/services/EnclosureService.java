package be.thibaut.arche.bll.services;

import be.thibaut.arche.dl.entities.Enclosure;

import java.util.List;

public interface EnclosureService {

    List<Enclosure> findAll();

    Enclosure findById(Integer id);

    Enclosure create(Enclosure enclosure);

    Enclosure update(Integer id, Enclosure enclosure);
}
