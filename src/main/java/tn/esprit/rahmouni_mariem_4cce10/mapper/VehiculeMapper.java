package tn.esprit.rahmouni_mariem_4cce10.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.rahmouni_mariem_4cce10.domain.Vehicule;
import tn.esprit.rahmouni_mariem_4cce10.dto.VehiculeDTO;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(source = "immatricula", target = "matricule")
    @Mapping(source = "model", target = "modele")
    VehiculeDTO toDTO(Vehicule vehicule);

    @Mapping(source = "matricule", target = "immatricula")
    @Mapping(source = "modele", target = "model")
    Vehicule toEntity(VehiculeDTO vehiculeDTO);
}