package com.gestion.film.repository;

import com.gestion.film.entities.Film;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FilmRepository extends JpaRepository<Film, Integer> {

    Optional<Film> findByTitre(String titre);
}
