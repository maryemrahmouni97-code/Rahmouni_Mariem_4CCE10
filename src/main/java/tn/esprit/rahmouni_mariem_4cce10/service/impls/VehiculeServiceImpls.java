
package tn.esprit.rahmouni_mariem_4cce10.service.impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.esprit.rahmouni_mariem_4cce10.domain.Agence;
import tn.esprit.rahmouni_mariem_4cce10.domain.Vehicule;
import tn.esprit.rahmouni_mariem_4cce10.domain.CategorieVehicule;
import tn.esprit.rahmouni_mariem_4cce10.domain.StatutVehicule;

import tn.esprit.rahmouni_mariem_4cce10.dto.VehiculeDTO;
import tn.esprit.rahmouni_mariem_4cce10.dto.VehiculeRequestDTO;
import tn.esprit.rahmouni_mariem_4cce10.dto.NbVehiculesAgenceDTO;

import tn.esprit.rahmouni_mariem_4cce10.mapper.VehiculeMapper;
import tn.esprit.rahmouni_mariem_4cce10.repository.IAgenceRepository;
import tn.esprit.rahmouni_mariem_4cce10.repository.IVehiculeRepository;
import tn.esprit.rahmouni_mariem_4cce10.service.IVehiculeServices;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class VehiculeServiceImpls implements IVehiculeServices {

    private static final String AGENCE_NOT_FOUND =
            "Agence introuvable avec l'id : ";

    private static final String VEHICULE_NOT_FOUND =
            "Véhicule introuvable avec l'id : ";

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final VehiculeMapper vehiculeMapper;


    // ==================== CRUD ====================

    @Override
    public VehiculeDTO create(VehiculeRequestDTO dto) {

        if (vehiculeRepository.existsByImmatricula(dto.immatriculation())) {
            throw new IllegalArgumentException(
                    "Cette immatriculation existe déjà : " + dto.immatriculation()
            );
        }

        Agence agence = agenceRepository.findById(dto.agenceId())
                .orElseThrow(() -> new EntityNotFoundException(
                        AGENCE_NOT_FOUND + dto.agenceId()
                ));

        Vehicule vehicule = new Vehicule();

        vehicule.setImmatricula(dto.immatriculation());
        vehicule.setMarque(dto.marque());
        vehicule.setModel(dto.modele());
        vehicule.setCategorie(dto.categorie());
        vehicule.setTarifJournalier(dto.tarifJournalier());
        vehicule.setAgence(agence);

        return vehiculeMapper.toDTO(vehiculeRepository.save(vehicule));
    }


    @Override
    public VehiculeDTO create(VehiculeDTO dto) {

        if (vehiculeRepository.existsByImmatricula(dto.matricule())) {
            throw new IllegalArgumentException(
                    "Cette immatriculation existe déjà : " + dto.matricule()
            );
        }

        Vehicule vehicule = vehiculeMapper.toEntity(dto);

        return vehiculeMapper.toDTO(vehiculeRepository.save(vehicule));
    }


    @Override
    @Transactional(readOnly = true)
    public VehiculeDTO findbyId(long id) {

        Vehicule vehicule = vehiculeRepository.findByIdAvecEquipements(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        VEHICULE_NOT_FOUND + id
                ));

        return vehiculeMapper.toDTO(vehicule);
    }


    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findAll() {

        return vehiculeRepository.findAll()
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }


    @Override
    public void deleteById(long id) {

        if (!vehiculeRepository.existsById(id)) {
            throw new EntityNotFoundException(VEHICULE_NOT_FOUND + id);
        }

        vehiculeRepository.deleteById(id);
    }


    @Override
    public VehiculeDTO update(VehiculeDTO dto) {

        Vehicule vehicule = vehiculeRepository.findById(dto.idVehicule())
                .orElseThrow(() -> new EntityNotFoundException(
                        VEHICULE_NOT_FOUND + dto.idVehicule()
                ));

        // Modifier uniquement les propriétés présentes dans VehiculeDTO.
        // Les autres propriétés sont conservées.
        vehicule.setMarque(dto.marque());
        vehicule.setModel(dto.modele());
        vehicule.setImmatricula(dto.matricule());

        return vehiculeMapper.toDTO(vehiculeRepository.save(vehicule));
    }


    // ==================== AFFECTATION AGENCE ====================

    @Override
    public VehiculeDTO assignAgence(Long idVehicule, Long idAgence) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException(
                        VEHICULE_NOT_FOUND + idVehicule
                ));

        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException(
                        AGENCE_NOT_FOUND + idAgence
                ));

        vehicule.setAgence(agence);

        return vehiculeMapper.toDTO(vehiculeRepository.save(vehicule));
    }


    @Override
    public void unassignAgence(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException(
                        VEHICULE_NOT_FOUND + idVehicule
                ));

        vehicule.setAgence(null);

        vehiculeRepository.save(vehicule);
    }


    // ==================== K1 - K10 ====================

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findByMarque(String marque) {

        return vehiculeRepository.findByMarque(marque)
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }


    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findByCategorieAndStatut(
            CategorieVehicule categorie,
            StatutVehicule statut) {

        return vehiculeRepository.findByCategorieAndStatut(categorie, statut)
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }


    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findByTarifBetween(
            BigDecimal min,
            BigDecimal max) {

        return vehiculeRepository
                .findByTarifJournalierBetweenOrderByTarifJournalierAsc(min, max)
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }


    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findByModelContaining(String motCle) {

        return vehiculeRepository.findByModelContainingIgnoreCase(motCle)
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }


    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findByCategories(
            List<CategorieVehicule> categories) {

        return vehiculeRepository.findByCategorieIn(categories)
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }


    @Override
    @Transactional(readOnly = true)
    public boolean existsByImmatricula(String immatriculation) {

        return vehiculeRepository.existsByImmatricula(immatriculation);
    }


    @Override
    @Transactional(readOnly = true)
    public long countByStatut(StatutVehicule statut) {

        return vehiculeRepository.countByStatut(statut);
    }


    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findTop3Cheapest() {

        return vehiculeRepository.findTop3ByOrderByTarifJournalierAsc()
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }


    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findByAgenceId(Long agenceId) {

        return vehiculeRepository.findByAgence_IdAgence(agenceId)
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }


    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findWithoutAgence() {

        return vehiculeRepository.findByAgenceIsNull()
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }


    // ==================== J1 - J8 ====================

    // J1
    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findByVilleAgence(String ville) {

        return vehiculeRepository.findByVilleAgence(ville)
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }


    // J2
    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findByEquipement(String libelle) {

        return vehiculeRepository.findByEquipement(libelle)
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }


    // J3
    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findAvecAuMoinsNEquipements(long n) {

        return vehiculeRepository.findAvecAuMoinsNEquipements(n)
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }


    // J4
    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findReservesParClient(Long clientId) {

        return vehiculeRepository.findReservesParClient(clientId)
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }


    // J5
    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findJamaisReserves() {

        return vehiculeRepository.findJamaisReserves()
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }


    // J6
    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findEnMaintenanceLe(LocalDate date) {

        return vehiculeRepository.findEnMaintenanceLe(date)
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }


    // J7
    @Override
    @Transactional(readOnly = true)
    public VehiculeDTO findByIdAvecEquipements(Long id) {

        Vehicule vehicule = vehiculeRepository.findByIdAvecEquipements(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        VEHICULE_NOT_FOUND + id
                ));

        return vehiculeMapper.toDTO(vehicule);
    }


    // J8
    @Override
    @Transactional(readOnly = true)
    public List<NbVehiculesAgenceDTO> compterParAgence() {

        return vehiculeRepository.compterParAgence();
    }


    // ==================== SCHEDULED TASKS ====================

    @Override
    @Scheduled(fixedRate = 60000)
    public void vehiculesDispo() {

        log.info("Vérification périodique des véhicules disponibles.");
    }


    @Override
    @Scheduled(cron = "0 0 8 * * MON")
    public void alert() {

        log.info("Exécution de la tâche hebdomadaire d'alerte.");
    }
}
