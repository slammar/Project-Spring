package com.gestion.film.service;

import com.gestion.film.entities.Categorie;
import com.gestion.film.entities.Film;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IServiceCategorie {
    public Categorie createCategorie(Categorie categorie);
    public List<Categorie> getAllCategories();
}
