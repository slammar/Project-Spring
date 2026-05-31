package com.gestion.film.repository;

import com.gestion.film.entities.Acteur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActeurRepository extends JpaRepository<Acteur,Integer> {
}
