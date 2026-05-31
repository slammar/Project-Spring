package com.gestion.film.service;

import com.gestion.film.entities.Film;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service

public interface IServiceFilm {
    public Film createFilm(Film f);
    public Optional<Film> findFilmById(int id);
    public List<Film> findAllFilms();
    public Film updateFilm(Film f);
    public Boolean deleteFilm(int id);
    public Film patchFilm(int id, Film f);
}
