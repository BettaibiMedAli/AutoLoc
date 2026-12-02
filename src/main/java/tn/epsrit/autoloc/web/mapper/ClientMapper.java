package tn.epsrit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.epsrit.autoloc.domain.enums.Client;
import tn.epsrit.autoloc.web.dto.ClientDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    @Mapping(target = "reservations", ignore = true)
    Client toEntity(ClientDTO dto);

    ClientDTO toDto(Client entity);

    List<ClientDTO> toDtoList(List<Client> entities);
}
