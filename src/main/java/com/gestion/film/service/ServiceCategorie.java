package com.gestion.film.service;

import com.gestion.film.entities.Categorie;
import com.gestion.film.repository.CategorieRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ServiceCategorie implements IServiceCategorie {
   CategorieRepository categorieRepo;

    @Override
    public Categorie createCategorie(Categorie c) {
        return categorieRepo.save(c);
    }

    @Override
    public List<Categorie> getAllCategories() {
        return categorieRepo.findAll();
    }
}
