
package tn.esprit.rahmouni_mariem_4cce10.service;

import tn.esprit.rahmouni_mariem_4cce10.domain.Vehicule;
import tn.esprit.rahmouni_mariem_4cce10.domain.CategorieVehicule;
import tn.esprit.rahmouni_mariem_4cce10.domain.StatutVehicule;

import tn.esprit.rahmouni_mariem_4cce10.dto.VehiculeDTO;
import tn.esprit.rahmouni_mariem_4cce10.dto.VehiculeRequestDTO;
import tn.esprit.rahmouni_mariem_4cce10.dto.NbVehiculesAgenceDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeServices {

    // ==================== CRUD ====================

    VehiculeDTO create(VehiculeRequestDTO dto);

    VehiculeDTO create(VehiculeDTO dto);

    VehiculeDTO findbyId(long id);

    List<VehiculeDTO> findAll();

    void deleteById(long id);

    VehiculeDTO update(VehiculeDTO dto);


    // ==================== AFFECTATION AGENCE ====================

    VehiculeDTO assignAgence(Long idVehicule, Long idAgence);

    void unassignAgence(Long idVehicule, Long idEquipement);


    // ==================== K1 - K10 ====================

    List<VehiculeDTO> findByMarque(String marque);

    List<VehiculeDTO> findByCategorieAndStatut(
            CategorieVehicule categorie,
            StatutVehicule statut
    );

    List<VehiculeDTO> findByTarifBetween(
            BigDecimal min,
            BigDecimal max
    );

    List<VehiculeDTO> findByModelContaining(String motCle);

    List<VehiculeDTO> findByCategories(List<CategorieVehicule> categories);

    boolean existsByImmatricula(String immatriculation);

    long countByStatut(StatutVehicule statut);

    List<VehiculeDTO> findTop3Cheapest();

    List<VehiculeDTO> findByAgenceId(Long agenceId);

    List<VehiculeDTO> findWithoutAgence();


    // ==================== J1 - J8 ====================

    List<VehiculeDTO> findByVilleAgence(String ville);

    List<VehiculeDTO> findByEquipement(String libelle);

    List<VehiculeDTO> findAvecAuMoinsNEquipements(long n);

    List<VehiculeDTO> findReservesParClient(Long clientId);

    List<VehiculeDTO> findJamaisReserves();

    List<VehiculeDTO> findEnMaintenanceLe(LocalDate date);

    VehiculeDTO findByIdAvecEquipements(Long id);

    List<NbVehiculesAgenceDTO> compterParAgence();


    // ==================== SCHEDULED TASKS ====================

    void vehiculesDispo();

    void alert();
}
