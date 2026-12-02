package tn.epsrit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.epsrit.autoloc.domain.enums.Equipement;
import tn.epsrit.autoloc.domain.enums.Vehicule;
import tn.epsrit.autoloc.web.dto.VehiculeDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(target = "agence.idAgence", source = "agenceId")
    @Mapping(target = "equipements", source = "equipementIds")
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    Vehicule toEntity(VehiculeDTO dto);

    @Mapping(target = "agenceId", source = "agence.idAgence")
    @Mapping(target = "equipementIds", source = "equipements")
    VehiculeDTO toDto(Vehicule entity);

    List<VehiculeDTO> toDtoList(List<Vehicule> entities);

    // List<Equipement> <-> List<Long> : MapStruct utilise ces méthodes pour chaque élément
    default Long equipementToId(Equipement equipement) {
        return equipement == null ? null : equipement.getIdEquipement();
    }

    default Equipement idToEquipement(Long id) {
        if (id == null) {
            return null;
        }
        Equipement equipement = new Equipement();
        equipement.setIdEquipement(id);
        return equipement;
    }
}
