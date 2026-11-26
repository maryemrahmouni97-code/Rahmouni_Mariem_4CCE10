
package tn.esprit.rahmouni_mariem_4cce10.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.rahmouni_mariem_4cce10.domain.Vehicule;
import tn.esprit.rahmouni_mariem_4cce10.domain.CategorieVehicule;
import tn.esprit.rahmouni_mariem_4cce10.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    // K1 - Véhicules d'une marque
    List<Vehicule> findByMarque(String marque);

    // K2 - Véhicules d'une catégorie et d'un statut
    List<Vehicule> findByCategorieAndStatut(
            CategorieVehicule categorie,
            StatutVehicule statut);

    // K3 - Tarif entre min et max, tri croissant
    List<Vehicule> findByTarifJournalierBetweenOrderByTarifJournalierAsc(
            BigDecimal min,
            BigDecimal max);

    // K4 - Modèle contenant un mot-clé, sans tenir compte de la casse
    List<Vehicule> findByModelContainingIgnoreCase(String motCle);

    // K5 - Véhicules appartenant à une liste de catégories
    List<Vehicule> findByCategorieIn(List<CategorieVehicule> categories);

    // K6 - Vérifier si une immatriculation existe
    boolean existsByImmatricula(String immatriculation);

    // K7 - Compter les véhicules par statut
    long countByStatut(StatutVehicule statut);

    // K8 - Les 3 véhicules les moins chers
    List<Vehicule> findTop3ByOrderByTarifJournalierAsc();

    // K9 - Véhicules d'une agence par ID
    List<Vehicule> findByAgence_IdAgence(Long agenceId);

    // K10 - Véhicules sans agence
    List<Vehicule> findByAgenceIsNull();
}
