package com.gestion.film.controller;

import com.gestion.film.entities.Film;
import com.gestion.film.service.IServiceFilm;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/films")
@AllArgsConstructor
public class RestFilmController {
    IServiceFilm iServiceFilm;
    @ApiResponses(value= {
            @ApiResponse(responseCode = "302", description = "Film Found"),
            @ApiResponse(responseCode = "400",description = "Film not found")
    })
    @GetMapping("")
    public List<Film> getAllFilms() {
        return iServiceFilm.findAllFilms();

    }

    @PostMapping("/add")
    public Film addFilm(@RequestBody Film film) {
       return iServiceFilm.createFilm(film);
    }
    //delete
    @DeleteMapping("/{id}")
    public Boolean deleteFilm(@PathVariable int id) {
        return iServiceFilm.deleteFilm(id);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getFilmById(@PathVariable int id) {
        Optional<Film> film = iServiceFilm.findFilmById(id);
        if (film.isPresent()) {
            return new ResponseEntity<>(film.get(), HttpStatus.FOUND);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

    @PutMapping("/update")
    public Film updateFilm(@RequestBody Film film) {
        return iServiceFilm.updateFilm(film);
    }
//patch partiellement update
    @PatchMapping("/{id}")
    public Film patchFilm(@PathVariable int id,@RequestBody Film updatefilm) {

      return iServiceFilm.patchFilm(id, updatefilm);
    }


}
