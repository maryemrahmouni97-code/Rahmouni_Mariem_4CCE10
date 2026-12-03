
package tn.esprit.rahmouni_mariem_4cce10.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import tn.esprit.rahmouni_mariem_4cce10.domain.CategorieVehicule;
import tn.esprit.rahmouni_mariem_4cce10.domain.StatutVehicule;

import tn.esprit.rahmouni_mariem_4cce10.dto.VehiculeDTO;
import tn.esprit.rahmouni_mariem_4cce10.dto.VehiculeRequestDTO;
import tn.esprit.rahmouni_mariem_4cce10.dto.NbVehiculesAgenceDTO;

import tn.esprit.rahmouni_mariem_4cce10.service.IVehiculeServices;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeRestController {

    private final IVehiculeServices vehiculeServices;


    // ==================== CRUD ====================

    // Ajouter un véhicule
    @PostMapping
    public VehiculeDTO add(@Valid @RequestBody VehiculeRequestDTO dto) {

        return vehiculeServices.create(dto);
    }


    // Chercher un véhicule par ID
    @GetMapping("/{id}")
    public VehiculeDTO getVehiculeById(@PathVariable Long id) {

        return vehiculeServices.findbyId(id);
    }


    // Afficher tous les véhicules
    @GetMapping
    public List<VehiculeDTO> getVehicules() {

        return vehiculeServices.findAll();
    }


    // Supprimer un véhicule
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {

        vehiculeServices.deleteById(id);
    }


    // Modifier un véhicule
    @PutMapping("/{id}")
    public VehiculeDTO update(
            @PathVariable Long id,
            @RequestBody VehiculeDTO vehiculeDTO) {

        VehiculeDTO dto = new VehiculeDTO(
                id,
                vehiculeDTO.marque(),
                vehiculeDTO.modele(),
                vehiculeDTO.matricule()
        );

        return vehiculeServices.update(dto);
    }


    // ==================== AFFECTATION AGENCE ====================

    // Affecter une agence à un véhicule
    @PutMapping("/{idVehicule}/agences/{idAgence}")
    public VehiculeDTO assignAgence(
            @PathVariable Long idVehicule,
            @PathVariable Long idAgence) {

        return vehiculeServices.assignAgence(idVehicule, idAgence);
    }


    // Désaffecter l'agence d'un véhicule
    @DeleteMapping("/{idVehicule}/agence")
    public void unassignAgence(@PathVariable Long idVehicule) {

        vehiculeServices.unassignAgence(idVehicule, null);
    }


    // ==================== K1 - K10 ====================

    // K1 - Recherche par marque
    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeDTO> findByMarque(
            @PathVariable String marque) {

        return vehiculeServices.findByMarque(marque);
    }


    // K2 - Recherche par catégorie et statut
    @GetMapping("/recherche/categorie-statut")
    public List<VehiculeDTO> findByCategorieAndStatut(
            @RequestParam CategorieVehicule categorie,
            @RequestParam StatutVehicule statut) {

        return vehiculeServices.findByCategorieAndStatut(categorie, statut);
    }


    // K3 - Recherche par intervalle de tarifs
    @GetMapping("/recherche/tarif")
    public List<VehiculeDTO> findByTarifBetween(
            @RequestParam BigDecimal min,
            @RequestParam BigDecimal max) {

        return vehiculeServices.findByTarifBetween(min, max);
    }


    // K4 - Recherche par mot-clé dans le modèle
    @GetMapping("/recherche/model")
    public List<VehiculeDTO> findByModelContaining(
            @RequestParam String motCle) {

        return vehiculeServices.findByModelContaining(motCle);
    }


    // K5 - Recherche par liste de catégories
    @GetMapping("/recherche/categories")
    public List<VehiculeDTO> findByCategories(
            @RequestParam List<CategorieVehicule> categories) {

        return vehiculeServices.findByCategories(categories);
    }


    // K6 - Vérifier si une immatriculation existe
    @GetMapping("/recherche/immatriculation")
    public boolean existsByImmatricula(
            @RequestParam String immatriculation) {

        return vehiculeServices.existsByImmatricula(immatriculation);
    }


    // K7 - Compter les véhicules par statut
    @GetMapping("/recherche/count-statut")
    public long countByStatut(@RequestParam StatutVehicule statut) {

        return vehiculeServices.countByStatut(statut);
    }


    // K8 - Les 3 véhicules les moins chers
    @GetMapping("/recherche/top3-cheapest")
    public List<VehiculeDTO> findTop3Cheapest() {

        return vehiculeServices.findTop3Cheapest();
    }


    // K9 - Recherche par agence
    @GetMapping("/recherche/agence/{agenceId}")
    public List<VehiculeDTO> findByAgenceId(
            @PathVariable Long agenceId) {

        return vehiculeServices.findByAgenceId(agenceId);
    }


    // K10 - Véhicules sans agence
    @GetMapping("/recherche/sans-agence")
    public List<VehiculeDTO> findWithoutAgence() {

        return vehiculeServices.findWithoutAgence();
    }


    // ==================== J1 - J8 : REQUETES JPQL ====================

    // J1 - Véhicules par ville de l'agence
    @GetMapping("/jpql/ville-agence/{ville}")
    public List<VehiculeDTO> findByVilleAgence(
            @PathVariable String ville) {

        return vehiculeServices.findByVilleAgence(ville);
    }


    // J2 - Véhicules possédant un équipement précis
    @GetMapping("/jpql/equipement/{libelle}")
    public List<VehiculeDTO> findByEquipement(
            @PathVariable String libelle) {

        return vehiculeServices.findByEquipement(libelle);
    }


    // J3 - Véhicules ayant au moins N équipements
    @GetMapping("/jpql/au-moins-n-equipements/{n}")
    public List<VehiculeDTO> findAvecAuMoinsNEquipements(
            @PathVariable long n) {

        return vehiculeServices.findAvecAuMoinsNEquipements(n);
    }


    // J4 - Véhicules réservés par un client
    @GetMapping("/jpql/reserves-par-client/{clientId}")
    public List<VehiculeDTO> findReservesParClient(
            @PathVariable Long clientId) {

        return vehiculeServices.findReservesParClient(clientId);
    }


    // J5 - Véhicules jamais réservés
    @GetMapping("/jpql/jamais-reserves")
    public List<VehiculeDTO> findJamaisReserves() {

        return vehiculeServices.findJamaisReserves();
    }


    // J6 - Véhicules en maintenance à une date donnée
    @GetMapping("/jpql/maintenance")
    public List<VehiculeDTO> findEnMaintenanceLe(
            @RequestParam LocalDate date) {

        return vehiculeServices.findEnMaintenanceLe(date);
    }


    // J7 - Récupérer un véhicule avec son agence et ses équipements
    @GetMapping("/jpql/avec-equipements/{id}")
    public VehiculeDTO findByIdAvecEquipements(
            @PathVariable Long id) {

        return vehiculeServices.findByIdAvecEquipements(id);
    }


    // J8 - Nombre de véhicules par agence
    @GetMapping("/jpql/count-par-agence")
    public List<NbVehiculesAgenceDTO> compterParAgence() {

        return vehiculeServices.compterParAgence();
    }
}
