package com.gestion.film.controller;
import com.gestion.film.entities.Categorie;
import com.gestion.film.service.IServiceCategorie;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/categories")
@AllArgsConstructor
public class RestCategorieController {
    IServiceCategorie iServiceCategorie;
    @ApiResponses(value = {
            @ApiResponse(responseCode ="302", description = "Categorie Found"),
            @ApiResponse(responseCode ="400", description = "Categorie Not Found")

    })
    @GetMapping("")
    public List<Categorie> getCategories(){
        return iServiceCategorie.getAllCategories();
    }
    @PostMapping("/add")
    public Categorie addCategorie(@RequestBody Categorie categorie){
        return iServiceCategorie.createCategorie(categorie);
    }
}
