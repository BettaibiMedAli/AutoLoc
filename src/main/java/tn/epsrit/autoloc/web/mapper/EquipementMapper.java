package tn.epsrit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.epsrit.autoloc.domain.enums.Equipement;
import tn.epsrit.autoloc.web.dto.EquipementDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EquipementMapper {

    @Mapping(target = "vehicules", ignore = true)
    Equipement toEntity(EquipementDTO dto);

    EquipementDTO toDto(Equipement entity);

    List<EquipementDTO> toDtoList(List<Equipement> entities);
}
