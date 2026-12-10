
package tn.epsrit.autoloc.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import tn.epsrit.autoloc.domain.enums.CategorieVehicule;
import tn.epsrit.autoloc.domain.enums.StatutReservation;
import tn.epsrit.autoloc.domain.enums.StatutVehicule;
import tn.epsrit.autoloc.domain.enums.Vehicule;

public interface IVehiculeService {
    Vehicule create(Vehicule vehicule);
    Vehicule update(Vehicule vehicule);
    Vehicule delete(Long id);
    Vehicule findById(Long id);
    List<Vehicule> findAll();

    // --- requêtes JPQL / dérivées ---
    Vehicule findByImmatriculation(String immatriculation);
    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByMarqueContaining(String marque);
    List<Vehicule> findByModeleStartingWith(String modele);
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);
    List<Vehicule> findByCategories(Collection<CategorieVehicule> categories);
    List<Vehicule> findByMarqueAndTarifInferieur(String marque, BigDecimal tarif);
    List<Vehicule> findDisponiblesOrderByTarifAsc();
    List<Vehicule> findAllOrderByTarifDesc();
    List<Vehicule> findByStatut(StatutVehicule statut);
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    List<Vehicule> findByAgence(Long agenceId);
    List<Vehicule> getVehiculesByAgence(Long idAgence);
    List<Object[]> countVehiculesByAgence();
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
    List<Vehicule> findDisponibles(LocalDate debut, LocalDate fin, Collection<StatutReservation> statuts);

    // --- Atelier 8 ---
    List<Vehicule> findByAgenceVille(String ville);
    Page<Vehicule> findByStatut(StatutVehicule statut, Pageable pageable);
    List<Vehicule> findByAgenceVilleAndCategorie(String ville, CategorieVehicule categorie);
    boolean existsByIdAndStatut(Long vehiculeId, StatutVehicule statut);
    long countByStatut(StatutVehicule statut);
    List<Vehicule> findAllOrderByTarifAsc();
    List<Vehicule> rechercherVehiculesDisponibles(String ville, CategorieVehicule categorie,
                                                  LocalDate dateDebut, LocalDate dateFin);
}
