package tn.epsrit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.epsrit.autoloc.domain.enums.Contrat;
import tn.epsrit.autoloc.web.dto.ContratDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ContratMapper {

    // reservation et paiements ne sont pas dans le DTO : ils sont gérés via /reservations et /paiements
    @Mapping(target = "reservation", ignore = true)
    @Mapping(target = "paiements", ignore = true)
    Contrat toEntity(ContratDTO dto);

    ContratDTO toDto(Contrat entity);

    List<ContratDTO> toDtoList(List<Contrat> entities);
}
