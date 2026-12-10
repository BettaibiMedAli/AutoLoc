
package tn.epsrit.autoloc.service;

import org.springframework.data.domain.Pageable;
import tn.epsrit.autoloc.web.dto.TopClientDTO;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import tn.epsrit.autoloc.domain.enums.Reservation;
import tn.epsrit.autoloc.domain.enums.StatutReservation;

public interface IReservationService {
    Reservation create(Reservation reservation);
    Reservation findById(Long id);
    List<Reservation> findAll();
    Reservation update(Reservation reservation);
    Reservation delete(Long id);

    // --- requêtes JPQL / dérivées ---
    List<Reservation> findByClient(Long clientId);
    List<Reservation> getReservationsByClient(Long idClient);
    List<Object[]> countReservationsByClient();
    List<Reservation> findByVehicule(Long vehiculeId);
    List<Reservation> findByStatut(StatutReservation statut);
    List<Reservation> findByDateDebutAfter(LocalDate date);
    List<Reservation> findByDateFinBefore(LocalDate date);
    Reservation changerStatut(Long reservationId, StatutReservation nouveauStatut);
    boolean existsChevauchement(Long vehiculeId, LocalDate debut, LocalDate fin,
                                Collection<StatutReservation> statuts);

    List<Reservation> findByDateDebutBetween(LocalDate debut, LocalDate fin);
    List<Reservation> findByDateFinAfter(LocalDate date);
    List<Reservation> findByStatutAndAgence(StatutReservation statut, Long agenceId);
    boolean existsByVehiculeAndStatut(Long vehiculeId, StatutReservation statut);
    List<TopClientDTO> topClients(Pageable pageable);
}
