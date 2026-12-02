package tn.epsrit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.epsrit.autoloc.domain.enums.Employe;
import tn.epsrit.autoloc.web.dto.EmployeDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeMapper {

    // agenceId -> new Agence() avec seulement l'id ; le service charge l'Agence réelle
    @Mapping(target = "agence.idAgence", source = "agenceId")
    Employe toEntity(EmployeDTO dto);

    @Mapping(target = "agenceId", source = "agence.idAgence")
    EmployeDTO toDto(Employe entity);

    List<EmployeDTO> toDtoList(List<Employe> entities);
}
