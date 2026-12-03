
package tn.esprit.rahmouni_mariem_4cce10.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import tn.esprit.rahmouni_mariem_4cce10.domain.CategorieVehicule;
import tn.esprit.rahmouni_mariem_4cce10.domain.StatutVehicule;
import tn.esprit.rahmouni_mariem_4cce10.domain.Vehicule;
import tn.esprit.rahmouni_mariem_4cce10.dto.NbVehiculesAgenceDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    // ==================== K1 - K10 : QUERY METHODS ====================

    // K1 - Recherche par marque
    List<Vehicule> findByMarque(String marque);

    // K2 - Recherche par catégorie et statut
    List<Vehicule> findByCategorieAndStatut(
            CategorieVehicule categorie,
            StatutVehicule statut
    );

    // K3 - Recherche par intervalle de tarifs
    List<Vehicule> findByTarifJournalierBetweenOrderByTarifJournalierAsc(
            BigDecimal min,
            BigDecimal max
    );

    // K4 - Recherche par mot-clé dans le modèle
    List<Vehicule> findByModelContainingIgnoreCase(String motCle);

    // K5 - Recherche par liste de catégories
    List<Vehicule> findByCategorieIn(List<CategorieVehicule> categories);

    // K6 - Vérifier si une immatriculation existe
    boolean existsByImmatricula(String immatriculation);

    // K7 - Compter les véhicules par statut
    long countByStatut(StatutVehicule statut);

    // K8 - Les 3 véhicules les moins chers
    List<Vehicule> findTop3ByOrderByTarifJournalierAsc();

    // K9 - Recherche par agence
    List<Vehicule> findByAgence_IdAgence(Long agenceId);

    // K10 - Véhicules sans agence
    List<Vehicule> findByAgenceIsNull();


    // ==================== J1 - J8 : REQUETES JPQL ====================

    // J1 - Véhicules par ville de l'agence
    @Query("""
            SELECT v
            FROM Vehicule v
            JOIN v.agence a
            WHERE a.ville = :ville
            """)
    List<Vehicule> findByVilleAgence(@Param("ville") String ville);


    // J2 - Véhicules possédant un équipement précis
    @Query("""
            SELECT DISTINCT v
            FROM Vehicule v
            JOIN v.equipements e
            WHERE e.labelle = :libelle
            """)
    List<Vehicule> findByEquipement(@Param("libelle") String libelle);


    // J3 - Véhicules ayant au moins N équipements
    @Query("""
            SELECT v
            FROM Vehicule v
            JOIN v.equipements e
            GROUP BY v
            HAVING COUNT(DISTINCT e) >= :n
            """)
    List<Vehicule> findAvecAuMoinsNEquipements(@Param("n") long n);


    // J4 - Véhicules réservés par un client
    @Query("""
            SELECT DISTINCT v
            FROM Vehicule v
            JOIN Reservation r ON r.vehicule = v
            JOIN r.client c
            WHERE c.idClient = :clientId
            """)
    List<Vehicule> findReservesParClient(
            @Param("clientId") Long clientId
    );


    // J5 - Véhicules qui n'ont jamais été réservés
    @Query("""
            SELECT v
            FROM Vehicule v
            WHERE NOT EXISTS (
                SELECT r
                FROM Reservation r
                WHERE r.vehicule = v
            )
            """)
    List<Vehicule> findJamaisReserves();


    // J6 - Véhicules en maintenance à une date donnée
    @Query("""
            SELECT DISTINCT v
            FROM Vehicule v
            JOIN Maintenance m ON m.vehicule = v
            WHERE m.dateDebut <= :date
            AND m.dateFin >= :date
            """)
    List<Vehicule> findEnMaintenanceLe(
            @Param("date") LocalDate date
    );


    // J7 - Récupérer un véhicule avec son agence et ses équipements
    @Query("""
            SELECT DISTINCT v
            FROM Vehicule v
            LEFT JOIN FETCH v.agence
            LEFT JOIN FETCH v.equipements
            WHERE v.idVehicule = :id
            """)
    Optional<Vehicule> findByIdAvecEquipements(@Param("id") Long id);


    // J8 - Nombre de véhicules par agence avec DTO projection
    @Query("""
            SELECT new tn.esprit.rahmouni_mariem_4cce10.dto.NbVehiculesAgenceDTO(
                a.nom,
                COUNT(v)
            )
            FROM Agence a
            LEFT JOIN a.vehicules v
            GROUP BY a.idAgence, a.nom
            """)
    List<NbVehiculesAgenceDTO> compterParAgence();
}
