
package tn.esprit.rahmouni_mariem_4cce10.service;

import tn.esprit.rahmouni_mariem_4cce10.domain.Vehicule;
import tn.esprit.rahmouni_mariem_4cce10.domain.CategorieVehicule;
import tn.esprit.rahmouni_mariem_4cce10.domain.StatutVehicule;
import tn.esprit.rahmouni_mariem_4cce10.dto.VehiculeDTO;
import tn.esprit.rahmouni_mariem_4cce10.dto.VehiculeRequestDTO;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeServices {

    // CRUD
    VehiculeDTO create(VehiculeRequestDTO vehiculeRequestDTO);
    VehiculeDTO create(VehiculeDTO vehiculeDTO);
    VehiculeDTO findbyId(long id);
    List<VehiculeDTO> findAll();
    void deleteById(long id);
    VehiculeDTO update(VehiculeDTO vehiculeDTO);

    // Affectation agence
    Vehicule assignAgence(Long idVehicule, Long idAgence);
    void unassignAgence(Long idVehicule, Long idEquipement);
    Vehicule addAndAssignAgence(Vehicule vehicule, Long idAgence);

    // K1 - Recherche par marque
    List<VehiculeDTO> findByMarque(String marque);

    // K2 - Catégorie et statut
    List<VehiculeDTO> findByCategorieAndStatut(
            CategorieVehicule categorie, StatutVehicule statut);

    // K3 - Tarif entre min et max
    List<VehiculeDTO> findByTarifBetween(BigDecimal min, BigDecimal max);

    // K4 - Modèle contenant un mot-clé
    List<VehiculeDTO> findByModelContaining(String motCle);

    // K5 - Liste de catégories
    List<VehiculeDTO> findByCategories(List<CategorieVehicule> categories);

    // K6 - Vérification immatriculation
    boolean existsByImmatricula(String immatriculation);

    // K7 - Nombre par statut
    long countByStatut(StatutVehicule statut);

    // K8 - Les 3 moins chers
    List<VehiculeDTO> findTop3Cheapest();

    // K9 - Véhicules d'une agence
    List<VehiculeDTO> findByAgenceId(Long agenceId);

    // K10 - Véhicules sans agence
    List<VehiculeDTO> findWithoutAgence();
}
