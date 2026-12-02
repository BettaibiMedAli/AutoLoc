package tn.epsrit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.epsrit.autoloc.domain.enums.Agence;
import tn.epsrit.autoloc.web.dto.AgenceDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AgenceMapper {

    @Mapping(target = "employes", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    Agence toEntity(AgenceDTO dto);

    AgenceDTO toDto(Agence entity);

    List<AgenceDTO> toDtoList(List<Agence> entities);
}
