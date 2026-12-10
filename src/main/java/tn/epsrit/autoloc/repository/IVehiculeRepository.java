package tn.epsrit.autoloc.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.epsrit.autoloc.domain.enums.CategorieVehicule;
import tn.epsrit.autoloc.domain.enums.StatutReservation;
import tn.epsrit.autoloc.domain.enums.StatutVehicule;
import tn.epsrit.autoloc.domain.enums.Vehicule;

public interface IVehiculeRepository extends JpaRepository<Vehicule,Long> {

    Optional<Vehicule> findByImmatriculation(String immatriculation);

    List<Vehicule> findByMarqueIgnoreCase(String marque);

    List<Vehicule> findByMarqueContainingIgnoreCase(String marque);

    List<Vehicule> findByModeleStartingWithIgnoreCase(String modele);

    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    List<Vehicule> findByMarqueIgnoreCaseAndStatut(String marque, StatutVehicule statut);

    List<Vehicule> findByCategorieIn(Collection<CategorieVehicule> categories);

    List<Vehicule> findByMarqueIgnoreCaseAndTarifJournalierLessThan(String marque, BigDecimal tarif);

    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    boolean existsByImmatriculation(String immatriculation);

    List<Vehicule> findByStatut(StatutVehicule statut);

    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findByAgence_IdAgence(Long agenceId);

    @Query("select v from Vehicule v where v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    @Query("""
            select a.idAgence, a.nom, count(v)
            from Agence a left join a.vehicules v
            group by a.idAgence, a.nom
            order by a.idAgence
            """)
    List<Object[]> countVehiculesByAgence();

    List<Vehicule> findByStatutAndAgence_IdAgence(StatutVehicule statut, Long agenceId);

    /** Véhicules (hors maintenance) sans réservation active qui chevauche la période. */
    @Query("""
            select v from Vehicule v
            where v.statut <> tn.epsrit.autoloc.domain.enums.StatutVehicule.MAINTENANCE
              and not exists (
                  select r.idReservation from Reservation r
                  where r.vehicule = v
                    and r.statut in :statuts
                    and r.dateDebut <= :fin
                    and r.dateFin >= :debut)
            """)
    List<Vehicule> findDisponibles(@Param("debut") LocalDate debut,
                                   @Param("fin") LocalDate fin,
                                   @Param("statuts") Collection<StatutReservation> statuts);

    /** Véhicules ayant une réservation CONFIRMEE dont la date de fin est antérieure à la date reçue. */
    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.reservations r " +
            "WHERE r.dateFin < :date AND " +
            "r.statut = tn.epsrit.autoloc.domain.enums.StatutReservation.CONFIRMEE")
    List<Vehicule> trouverVehiculesAReleaser(@Param("date") LocalDate date);

    // ===== Atelier 8 : Query Methods =====

    List<Vehicule> findByAgenceVille(String ville);

    Page<Vehicule> findByStatut(StatutVehicule statut, Pageable pageable);

    List<Vehicule> findByAgence_VilleAndCategorie(String ville, CategorieVehicule categorie);

    boolean existsByIdVehiculeAndStatut(Long vehiculeId, StatutVehicule statut);

    long countByStatut(StatutVehicule statut);

    List<Vehicule> findAllByOrderByTarifJournalierAsc();

    // ===== Atelier 8 : JPQL =====

    /** Véhicules DISPONIBLES d'une ville et d'une catégorie, sans réservation active qui chevauche la période. */
    @Query("""
            select v from Vehicule v
            where v.agence.ville = :ville
              and v.categorie = :categorie
              and v.statut = tn.epsrit.autoloc.domain.enums.StatutVehicule.DISPONIBLE
              and not exists (
                  select r.idReservation from Reservation r
                  where r.vehicule = v
                    and r.statut in (tn.epsrit.autoloc.domain.enums.StatutReservation.EN_ATTENTE,
                                     tn.epsrit.autoloc.domain.enums.StatutReservation.CONFIRMEE)
                    and r.dateDebut <= :dateFin
                    and r.dateFin >= :dateDebut)
            """)
    List<Vehicule> rechercherVehiculesDisponibles(@Param("ville") String ville,
                                                  @Param("categorie") CategorieVehicule categorie,
                                                  @Param("dateDebut") LocalDate dateDebut,
                                                  @Param("dateFin") LocalDate dateFin);
}
