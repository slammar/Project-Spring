package com.gestion.film.service;

import com.gestion.film.entities.Film;
import com.gestion.film.repository.FilmRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ServiceFilm implements IServiceFilm{
    FilmRepository filmRepo;

    @Override
    public Film createFilm(Film f){
        Optional<Film> film= filmRepo.findByTitre(f.getTitre());
        if (film.isEmpty()){
            return filmRepo.save(f);
        }
        return null;
    }

    @Override
    public Optional<Film> findFilmById(int id) {
        return filmRepo.findById(id);
    }

    @Override
    public List<Film> findAllFilms() {
        return filmRepo.findAll();
    }

    @Override
    public Film updateFilm(Film f) {
        return filmRepo.save(f);
    }

    @Override
    public Boolean deleteFilm(int id) {
        Optional<Film> film= filmRepo.findById(id);
        if (film.isPresent()){
            filmRepo.deleteById(id);
            return true;
        }
        return false;
    }
    @Override
    public Film patchFilm(int id, Film updateFilm){
        Optional<Film> film= filmRepo.findById(id);
        if (film.isPresent()){
            Film existFilm = film.get();
            if (updateFilm.getTitre() != null)
                existFilm.setTitre(updateFilm.getTitre());
            if (updateFilm.getDescription() != null)
                existFilm.setDescription(updateFilm.getDescription());
            if (updateFilm.getAnneeparution() !=0)
                existFilm.setAnneeparution(updateFilm.getAnneeparution());
            if (updateFilm.getCategorie() != null)
                existFilm.setCategorie(updateFilm.getCategorie());
            if (updateFilm.getActeur() != null)
                existFilm.setActeur(updateFilm.getActeur());
            return filmRepo.save(updateFilm);
        }

        return null;
    }

}
