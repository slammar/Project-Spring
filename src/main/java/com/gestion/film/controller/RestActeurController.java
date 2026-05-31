package com.gestion.film.controller;
import com.gestion.film.entities.Acteur;
import com.gestion.film.service.IServuceActeur;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/acteurs")
@AllArgsConstructor
public class RestActeurController {
    IServuceActeur iServuceActeur;
    @ApiResponses(value = {
            @ApiResponse(responseCode ="302", description = "Acteur Found"),
            @ApiResponse(responseCode ="400", description = "Acteur Not Found")
    })
    @GetMapping("")
    public List<Acteur> getActeurs(){
        return iServuceActeur.findAllActeurs();
    }
    @PostMapping("/add")
    public Acteur addActeur(@RequestBody Acteur acteur){
        return iServuceActeur.createActeur(acteur);
    }
}
