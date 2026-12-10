package tn.epsrit.autoloc.repository;

import org.springframework.data.domain.Pageable;
import tn.epsrit.autoloc.web.dto.TopClientDTO;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.epsrit.autoloc.domain.enums.Reservation;
import tn.epsrit.autoloc.domain.enums.StatutReservation;

public interface IReservationRepository extends JpaRepository<Reservation,Long> {

    List<Reservation> findByClient_IdClient(Long clientId);

    @Query("select r from Reservation r where r.client.idClient = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);

    @Query("""
            select c.idClient, c.nom, c.prenom, count(r)
            from Client c left join c.reservations r
            group by c.idClient, c.nom, c.prenom
            order by c.idClient
            """)
    List<Object[]> countReservationsByClient();

    List<Reservation> findByVehicule_IdVehicule(Long vehiculeId);

    List<Reservation> findByVehicule_IdVehiculeAndStatutNot(Long vehiculeId, StatutReservation statut);

    List<Reservation> findByStatut(StatutReservation statut);

    List<Reservation> findByDateDebutAfter(LocalDate date);

    List<Reservation> findByDateFinBefore(LocalDate date);

    /** Vrai si le véhicule a déjà une réservation (parmi les statuts donnés) qui chevauche la période. */
    @Query("""
            select count(r) > 0 from Reservation r
            where r.vehicule.idVehicule = :vehiculeId
              and r.statut in :statuts
              and r.dateDebut <= :fin
              and r.dateFin >= :debut
            """)
    boolean existsChevauchement(@Param("vehiculeId") Long vehiculeId,
                                @Param("debut") LocalDate debut,
                                @Param("fin") LocalDate fin,
                                @Param("statuts") Collection<StatutReservation> statuts);

    // ===== Atelier 8 : Query Methods =====

    List<Reservation> findByDateDebutBetween(LocalDate debut, LocalDate fin);

    List<Reservation> findByDateFinAfter(LocalDate date);

    List<Reservation> findByStatutAndVehicule_Agence_IdAgence(StatutReservation statut, Long agenceId);

    boolean existsByVehicule_IdVehiculeAndStatut(Long vehiculeId, StatutReservation statut);

    // ===== Atelier 8 : JPQL (agrégation + projection DTO) =====

    /** Clients classés par nombre de réservations (utiliser PageRequest.of(0, 5) pour le top 5). */
    @Query("""
            select new tn.epsrit.autoloc.web.dto.TopClientDTO(c.idClient, c.nom, c.prenom, count(r))
            from Reservation r join r.client c
            group by c.idClient, c.nom, c.prenom
            order by count(r) desc, c.idClient asc
            """)
    List<TopClientDTO> topClients(Pageable pageable);
}
