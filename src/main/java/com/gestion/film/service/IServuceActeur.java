package com.gestion.film.service;

import com.gestion.film.entities.Acteur;

import java.util.List;

public interface IServuceActeur {
    public Acteur createActeur(Acteur a);
    public List<Acteur> findAllActeurs();
}
