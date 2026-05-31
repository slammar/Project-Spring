package com.gestion.film.service;

import com.gestion.film.entities.Acteur;
import com.gestion.film.repository.ActeurRepository;

import java.util.List;

public class ServiceActeur implements IServuceActeur {
    ActeurRepository acteurRepository;
    @Override
    public Acteur createActeur(Acteur a) {
        return acteurRepository.save(a);
    }

    @Override
    public List<Acteur> findAllActeurs() {
        return acteurRepository.findAll();
    }
}
