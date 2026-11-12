
package tn.esprit.rahmouni_mariem_4cce10.service.impls;
import tn.esprit.rahmouni_mariem_4cce10.domain.Vehicule;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.rahmouni_mariem_4cce10.domain.Agence;
import tn.esprit.rahmouni_mariem_4cce10.exception.ResourceNotFoundException;
import tn.esprit.rahmouni_mariem_4cce10.repository.IAgenceRepository;
import tn.esprit.rahmouni_mariem_4cce10.repository.IVehiculeRepository;
import tn.esprit.rahmouni_mariem_4cce10.domain.Vehicule;
import tn.esprit.rahmouni_mariem_4cce10.service.IVehiculeServices;

import java.util.List;

@RequiredArgsConstructor
@Service
public class VehiculeServiceImpls implements IVehiculeServices {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;

    @Override
    public Vehicule create(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule findbyId(long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Vehicule not found with id : " + id));
    }

    @Override
    public List<Vehicule> findAll() {
        return vehiculeRepository.findAll();
    }

    @Override
    public void deleteById(long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public Vehicule update(Vehicule vehicule) {
        findbyId(vehicule.getIdVehicule());
        return vehiculeRepository.save(vehicule);
    }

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

    @Override
    public void unassignAgence(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Vehicule introuvable avec l'id : " + idVehicule));

        // Retirer l'agence associée au véhicule
        vehicule.setAgence(null);

        vehiculeRepository.save(vehicule);
    }
    @Override
    public Vehicule addAndAssignAgence(Vehicule vehicule, Long idAgence) {

        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Agence introuvable avec l'id : " + idAgence));

        vehicule.setAgence(agence);

        return vehiculeRepository.save(vehicule);
    }


}

