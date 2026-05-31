package com.gestion.film.controller;


import com.gestion.film.entities.Film;
import com.gestion.film.service.IServiceCategorie;
import com.gestion.film.service.IServiceFilm;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/film/")
@AllArgsConstructor
public class FilmController {
    IServiceFilm  iServiceFilm;
    IServiceCategorie iServiceCategorie;

    @GetMapping("all")
    public String listeFilms(Model model){
        model.addAttribute("films",iServiceFilm.findAllFilms());
        return "affiche";
    }

    @GetMapping("new")
    public String afficheNewForm(Model model){
        model.addAttribute("categories", iServiceCategorie.getAllCategories());
        return "ajout";
    }
    @PostMapping("add")
    public String add(Film f){
        iServiceFilm.createFilm(f);
        return "redirect:/film/all";
    }
    @GetMapping("delete/{id}")
    public String delete(@PathVariable int id){
        iServiceFilm.deleteFilm(id);
        return "redirect:/film/all";
    }
}
