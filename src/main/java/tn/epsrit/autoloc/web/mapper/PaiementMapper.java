package tn.epsrit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.epsrit.autoloc.domain.enums.Paiement;
import tn.epsrit.autoloc.web.dto.PaiementDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PaiementMapper {

    @Mapping(target = "contrat.idContrat", source = "contratId")
    Paiement toEntity(PaiementDTO dto);

    @Mapping(target = "contratId", source = "contrat.idContrat")
    PaiementDTO toDto(Paiement entity);

    List<PaiementDTO> toDtoList(List<Paiement> entities);
}
