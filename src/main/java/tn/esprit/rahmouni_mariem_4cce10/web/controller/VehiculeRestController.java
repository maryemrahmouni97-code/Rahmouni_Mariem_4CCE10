
package tn.esprit.rahmouni_mariem_4cce10.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rahmouni_mariem_4cce10.domain.Vehicule;
import tn.esprit.rahmouni_mariem_4cce10.service.impls.VehiculeServiceImpls;

import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeRestController {

    private final VehiculeServiceImpls vehiculeServices;

    // Ajouter un véhicule
    @PostMapping
    public Vehicule add(@RequestBody Vehicule vehicule) {
        return vehiculeServices.create(vehicule);
    }

    // Chercher un véhicule par ID
    @GetMapping("/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return vehiculeServices.findbyId(id);
    }

    // Afficher tous les véhicules
    @GetMapping
    public List<Vehicule> getVehicules() {
        return vehiculeServices.findAll();
    }

    // Supprimer un véhicule
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        vehiculeServices.deleteById(id);
    }

    // Modifier un véhicule
    @PutMapping("/{id}")
    public Vehicule update(
            @PathVariable Long id,
            @RequestBody Vehicule vehicule) {

        vehicule.setIdVehicule(id);
        return vehiculeServices.update(vehicule);
    }

    // Affecter une agence à un véhicule
    @PutMapping("/{idVehicule}/agences/{idAgence}")
    public Vehicule assignAgence(
            @PathVariable Long idVehicule,
            @PathVariable Long idAgence) {

        return vehiculeServices.assignAgence(idVehicule, idAgence);
    }

    // Désaffecter l'agence d'un véhicule
    @DeleteMapping("/{idVehicule}/agence")
    public void unassignAgence(
            @PathVariable Long idVehicule) {

        vehiculeServices.unassignAgence(idVehicule, null);
    }

    // Ajouter un véhicule et l'affecter à une agence
    @PostMapping("/addAndAssignAgence/{idAgence}")
    public Vehicule addAndAssignAgence(
            @RequestBody Vehicule vehicule,
            @PathVariable Long idAgence) {

        return vehiculeServices.addAndAssignAgence(vehicule, idAgence);
    }
}
