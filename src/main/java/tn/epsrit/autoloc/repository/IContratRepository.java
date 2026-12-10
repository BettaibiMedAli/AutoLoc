package tn.epsrit.autoloc.repository;

import tn.epsrit.autoloc.web.dto.ChiffreAffaireAgenceDTO;


import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.epsrit.autoloc.domain.enums.Contrat;

public interface IContratRepository extends JpaRepository<Contrat,Long> {

    @Query("SELECT c FROM Contrat c JOIN c.reservation r " +
            "WHERE r.dateFin BETWEEN :dateDebut AND :dateFin")
    List<Contrat> trouverContratsAEcheanceProche(
            @Param("dateDebut") LocalDate dateDebut,
            @Param("dateFin") LocalDate dateFin
    );

    // ===== Atelier 8 : JPQL (agrégation + projection DTO) =====

    /** Chiffre d'affaires = somme des montants des contrats VALIDES, regroupés par agence du véhicule réservé. */
    @Query("""
            select new tn.epsrit.autoloc.web.dto.ChiffreAffaireAgenceDTO(a.idAgence, a.nom, sum(c.montantTotal))
            from Contrat c join c.reservation r join r.vehicule v join v.agence a
            where c.valide = true
            group by a.idAgence, a.nom
            order by sum(c.montantTotal) desc
            """)
    List<ChiffreAffaireAgenceDTO> chiffreAffaireParAgence();
}
