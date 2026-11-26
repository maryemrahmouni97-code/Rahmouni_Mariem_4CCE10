package tn.esprit.rahmouni_mariem_4cce10.service.impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import tn.esprit.rahmouni_mariem_4cce10.domain.Agence;
import tn.esprit.rahmouni_mariem_4cce10.domain.CategorieVehicule;
import tn.esprit.rahmouni_mariem_4cce10.domain.StatutVehicule;
import tn.esprit.rahmouni_mariem_4cce10.domain.Vehicule;
import tn.esprit.rahmouni_mariem_4cce10.dto.VehiculeDTO;
import tn.esprit.rahmouni_mariem_4cce10.dto.VehiculeRequestDTO;
import tn.esprit.rahmouni_mariem_4cce10.mapper.VehiculeMapper;
import tn.esprit.rahmouni_mariem_4cce10.repository.IAgenceRepository;
import tn.esprit.rahmouni_mariem_4cce10.repository.IVehiculeRepository;
import tn.esprit.rahmouni_mariem_4cce10.service.IVehiculeServices;

import java.math.BigDecimal;
import java.util.List;

@RequiredArgsConstructor
@Service
public class VehiculeServiceImpls implements IVehiculeServices {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final VehiculeMapper vehiculeMapper;

    // ==================== CRUD ====================

    // Création avec DTO de validation + K6
    @Override
    public VehiculeDTO create(VehiculeRequestDTO dto) {

        // K6 : vérifier si l'immatriculation existe déjà
        if (vehiculeRepository.existsByImmatricula(dto.immatriculation())) {
            throw new IllegalArgumentException(
                    "Cette immatriculation existe déjà : "
                            + dto.immatriculation());
        }

        Agence agence = agenceRepository.findById(dto.agenceId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Agence introuvable avec l'id : " + dto.agenceId()));

        Vehicule vehicule = new Vehicule();

        vehicule.setImmatricula(dto.immatriculation());
        vehicule.setMarque(dto.marque());
        vehicule.setModel(dto.modele());
        vehicule.setCategorie(dto.categorie());
        vehicule.setTarifJournalier(dto.tarifJournalier());
        vehicule.setAgence(agence);

        Vehicule savedVehicule = vehiculeRepository.save(vehicule);

        return vehiculeMapper.toDTO(savedVehicule);
    }

    // Ancienne méthode de création + K6
    @Override
    public VehiculeDTO create(VehiculeDTO vehiculeDTO) {

        Vehicule vehicule = vehiculeMapper.toEntity(vehiculeDTO);

        if (vehiculeRepository.existsByImmatricula(
                vehicule.getImmatricula())) {
            throw new IllegalArgumentException(
                    "Cette immatriculation existe déjà : "
                            + vehicule.getImmatricula());
        }

        Vehicule savedVehicule = vehiculeRepository.save(vehicule);

        return vehiculeMapper.toDTO(savedVehicule);
    }

    // Recherche par ID
    @Override
    public VehiculeDTO findbyId(long id) {

        Vehicule vehicule = vehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Vehicule not found with id : " + id));

        return vehiculeMapper.toDTO(vehicule);
    }

    // Recherche de tous les véhicules
    @Override
    public List<VehiculeDTO> findAll() {

        return vehiculeRepository.findAll()
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }

    // Suppression
    @Override
    public void deleteById(long id) {

        if (!vehiculeRepository.existsById(id)) {
            throw new EntityNotFoundException(
                    "Vehicule not found with id : " + id);
        }

        vehiculeRepository.deleteById(id);
    }

    // Modification
    @Override
    public VehiculeDTO update(VehiculeDTO vehiculeDTO) {

        Vehicule vehicule = vehiculeMapper.toEntity(vehiculeDTO);

        findbyId(vehicule.getIdVehicule());

        Vehicule updatedVehicule = vehiculeRepository.save(vehicule);

        return vehiculeMapper.toDTO(updatedVehicule);
    }

    // ==================== AFFECTATION AGENCE ====================

    // Affecter une agence à un véhicule
    @Override
    public Vehicule assignAgence(Long idVehicule, Long idAgence) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Vehicule introuvable avec l'id : " + idVehicule));

        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Agence introuvable avec l'id : " + idAgence));

        vehicule.setAgence(agence);

        return vehiculeRepository.save(vehicule);
    }

    // Désaffecter l'agence d'un véhicule
    @Override
    public void unassignAgence(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Vehicule introuvable avec l'id : " + idVehicule));

        vehicule.setAgence(null);

        vehiculeRepository.save(vehicule);
    }

    // Ajouter un véhicule et l'affecter à une agence
    @Override
    public Vehicule addAndAssignAgence(Vehicule vehicule, Long idAgence) {

        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Agence introuvable avec l'id : " + idAgence));

        vehicule.setAgence(agence);

        return vehiculeRepository.save(vehicule);
    }

    // ==================== KEYWORDS K1 - K10 ====================

    // K1 - Recherche par marque
    @Override
    public List<VehiculeDTO> findByMarque(String marque) {

        return vehiculeRepository.findByMarque(marque)
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }

    // K2 - Recherche par catégorie et statut
    @Override
    public List<VehiculeDTO> findByCategorieAndStatut(
            CategorieVehicule categorie, StatutVehicule statut) {

        return vehiculeRepository.findByCategorieAndStatut(categorie, statut)
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }

    // K3 - Tarif entre min et max
    @Override
    public List<VehiculeDTO> findByTarifBetween(
            BigDecimal min, BigDecimal max) {

        return vehiculeRepository
                .findByTarifJournalierBetweenOrderByTarifJournalierAsc(min, max)
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }

    // K4 - Recherche par mot-clé dans le modèle
    @Override
    public List<VehiculeDTO> findByModelContaining(String motCle) {

        return vehiculeRepository.findByModelContainingIgnoreCase(motCle)
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }

    // K5 - Recherche par liste de catégories
    @Override
    public List<VehiculeDTO> findByCategories(
            List<CategorieVehicule> categories) {

        return vehiculeRepository.findByCategorieIn(categories)
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }

    // K6 - Vérifier si une immatriculation existe
    @Override
    public boolean existsByImmatricula(String immatriculation) {

        return vehiculeRepository.existsByImmatricula(immatriculation);
    }

    // K7 - Compter les véhicules par statut
    @Override
    public long countByStatut(StatutVehicule statut) {

        return vehiculeRepository.countByStatut(statut);
    }

    // K8 - Les 3 véhicules les moins chers
    @Override
    public List<VehiculeDTO> findTop3Cheapest() {

        return vehiculeRepository.findTop3ByOrderByTarifJournalierAsc()
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }

    // K9 - Recherche par agence
    @Override
    public List<VehiculeDTO> findByAgenceId(Long agenceId) {

        return vehiculeRepository.findByAgence_IdAgence(agenceId)
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }

    // K10 - Véhicules sans agence
    @Override
    public List<VehiculeDTO> findWithoutAgence() {

        return vehiculeRepository.findByAgenceIsNull()
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }
}