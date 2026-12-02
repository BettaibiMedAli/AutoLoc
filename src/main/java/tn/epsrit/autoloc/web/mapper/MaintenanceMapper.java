package tn.epsrit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.epsrit.autoloc.domain.enums.Maintenance;
import tn.epsrit.autoloc.web.dto.MaintenanceDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MaintenanceMapper {

    @Mapping(target = "vehicule.idVehicule", source = "vehiculeId")
    Maintenance toEntity(MaintenanceDTO dto);

    @Mapping(target = "vehiculeId", source = "vehicule.idVehicule")
    MaintenanceDTO toDto(Maintenance entity);

    List<MaintenanceDTO> toDtoList(List<Maintenance> entities);
}
