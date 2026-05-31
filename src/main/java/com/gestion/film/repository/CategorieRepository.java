package com.gestion.film.repository;

import com.gestion.film.entities.Categorie;
import com.gestion.film.entities.Film;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategorieRepository extends JpaRepository<Categorie, Integer> {

}
