package tn.esprit.rahmouni_mariem_4cce10.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rahmouni_mariem_4cce10.domain.Agence;
import tn.esprit.rahmouni_mariem_4cce10.service.impls.AgenceServiceImpls;

import java.util.List;

@RequestMapping("agences")
@RestController
@RequiredArgsConstructor
public class AgenceRestController {

    private final AgenceServiceImpls agenceServices;

    @PostMapping
    public Agence add(@RequestBody Agence agence) {
        return agenceServices.create(agence);
    }

    @GetMapping("/id/{id}")
    public Agence getAgenceById(@PathVariable Long id) {
        return agenceServices.findbyId(id);
    }

    @GetMapping
    public List<Agence> getAgences() {
        return agenceServices.findAll();
    }

    @DeleteMapping("/id/{id}")
    public void delete(@PathVariable Long id) {
        agenceServices.deleteById(id);
    }

    //@PutMapping("/{id}")
    //public Agence update(
    //        @PathVariable Long id,
    //        @RequestBody Agence agence) {
    //    agence.setIdAgence(id);
    //    return agenceServices.update(agence);
    //}

    @Operation(summary = "Recherche agence par identifiant")
    @GetMapping("/details/{id}")
    public Agence getById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        return agenceServices.findbyId(id);
    }

    @Operation(summary = "Recherche par nom")
    @GetMapping("/nom/{nom}")
    public Agence getByNom(@Parameter(description = "Nom") @PathVariable String nom) {
        return agenceServices.getByNom(nom);
    }

    @Operation(summary = "Recherche par ville et adresse")
    @GetMapping("/recherche/{ville}/{adresse}")
    public List<Agence> getByVilleAndAdresse(
            @PathVariable String ville,
            @PathVariable String adresse) {
        return agenceServices.getByVilleAndAdresse(ville, adresse);
    }
}