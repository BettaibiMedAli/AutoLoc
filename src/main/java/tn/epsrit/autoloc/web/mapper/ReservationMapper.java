package tn.epsrit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import tn.epsrit.autoloc.domain.enums.Client;
import tn.epsrit.autoloc.domain.enums.Contrat;
import tn.epsrit.autoloc.domain.enums.Reservation;
import tn.epsrit.autoloc.domain.enums.Vehicule;
import tn.epsrit.autoloc.web.dto.ReservationDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    // Les relations sont reconstruites comme des "stubs" (id seul) ;
    // ReservationServiceImpl charge ensuite les vraies entités en base.
    @Mapping(target = "client", source = "clientId", qualifiedByName = "clientFromId")
    @Mapping(target = "vehicule", source = "vehiculeId", qualifiedByName = "vehiculeFromId")
    @Mapping(target = "contrat", source = "contratId", qualifiedByName = "contratFromId")
    Reservation toEntity(ReservationDTO dto);

    @Mapping(target = "clientId", source = "client.idClient")
    @Mapping(target = "vehiculeId", source = "vehicule.idVehicule")
    @Mapping(target = "contratId", source = "contrat.idContrat")
    ReservationDTO toDto(Reservation entity);

    List<ReservationDTO> toDtoList(List<Reservation> entities);

    @Named("clientFromId")
    default Client clientFromId(Long id) {
        if (id == null) {
            return null;
        }
        Client client = new Client();
        client.setIdClient(id);
        return client;
    }

    @Named("vehiculeFromId")
    default Vehicule vehiculeFromId(Long id) {
        if (id == null) {
            return null;
        }
        Vehicule vehicule = new Vehicule();
        vehicule.setIdVehicule(id);
        return vehicule;
    }

    // Important : null si pas de contrat, sinon le service créerait un contrat vide en base
    @Named("contratFromId")
    default Contrat contratFromId(Long id) {
        if (id == null) {
            return null;
        }
        Contrat contrat = new Contrat();
        contrat.setIdContrat(id);
        return contrat;
    }
}
