
package tn.epsrit.autoloc.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.epsrit.autoloc.domain.enums.Agence;
import tn.epsrit.autoloc.domain.enums.CategorieVehicule;
import tn.epsrit.autoloc.domain.enums.Equipement;
import tn.epsrit.autoloc.domain.enums.StatutReservation;
import tn.epsrit.autoloc.domain.enums.StatutVehicule;
import tn.epsrit.autoloc.domain.enums.Vehicule;
import tn.epsrit.autoloc.exception.ResourceNotFoundException;
import tn.epsrit.autoloc.repository.IAgenceRepository;
import tn.epsrit.autoloc.repository.IEquipementRepository;
import tn.epsrit.autoloc.repository.IVehiculeRepository;
import tn.epsrit.autoloc.service.IVehiculeService;

@Service
public class VehiculeServiceImpl implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;

    public VehiculeServiceImpl(IVehiculeRepository vehiculeRepository,
                               IAgenceRepository agenceRepository,
                               IEquipementRepository equipementRepository) {
        this.vehiculeRepository = vehiculeRepository;
        this.agenceRepository = agenceRepository;
        this.equipementRepository = equipementRepository;
    }

    /** Remplace l'Agence "stub" (id seul, venant du DTO) par l'entité gérée en base. */
    private Agence resolveAgence(Agence agence) {
        if (agence == null || agence.getIdAgence() == null) {
            return null;
        }
        return agenceRepository.findById(agence.getIdAgence())
                .orElseThrow(() -> new ResourceNotFoundException("Agence", agence.getIdAgence()));
    }

    /** Idem pour les équipements (obligatoire : cascade PERSIST refuse les entités détachées). */
    private List<Equipement> resolveEquipements(List<Equipement> equipements) {
        List<Equipement> resolved = new ArrayList<>();
        if (equipements == null) {
            return resolved;
        }
        equipements.stream()
                .filter(Objects::nonNull)
                .map(Equipement::getIdEquipement)
                .filter(Objects::nonNull)
                .distinct()
                .forEach(id -> resolved.add(equipementRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Equipement", id))));
        return resolved;
    }

    @Override
    public Vehicule create(Vehicule vehicule) {
        if (vehicule.getIdVehicule() != null) {
            throw new IllegalArgumentException("Un nouveau vehicule ne doit pas avoir d'identifiant");
        }
        vehicule.setAgence(resolveAgence(vehicule.getAgence()));
        vehicule.setEquipements(resolveEquipements(vehicule.getEquipements()));
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule update(Vehicule vehicule) {
        Vehicule existing = findById(vehicule.getIdVehicule());
        existing.setImmatriculation(vehicule.getImmatriculation());
        existing.setMarque(vehicule.getMarque());
        existing.setModele(vehicule.getModele());
        existing.setCategorie(vehicule.getCategorie());
        existing.setTarifJournalier(vehicule.getTarifJournalier());
        existing.setStatut(vehicule.getStatut());
        existing.setAgence(resolveAgence(vehicule.getAgence()));
        existing.setEquipements(resolveEquipements(vehicule.getEquipements()));
        return vehiculeRepository.save(existing);
    }

    @Override
    public Vehicule delete(Long id) {
        Vehicule existing = findById(id);
        vehiculeRepository.delete(existing);
        return existing;
    }

    @Override
    public Vehicule findById(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
    }

    @Override
    public List<Vehicule> findAll() {
        return vehiculeRepository.findAll();
    }

    // ---------- requêtes JPQL / dérivées ----------

    @Override
    public Vehicule findByImmatriculation(String immatriculation) {
        return vehiculeRepository.findByImmatriculation(immatriculation)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Aucun véhicule avec l'immatriculation " + immatriculation));
    }

    @Override
    public List<Vehicule> findByMarque(String marque) {
        return vehiculeRepository.findByMarqueIgnoreCase(marque);
    }

    @Override
    public List<Vehicule> findByMarqueContaining(String marque) {
        return vehiculeRepository.findByMarqueContainingIgnoreCase(marque);
    }

    @Override
    public List<Vehicule> findByModeleStartingWith(String modele) {
        return vehiculeRepository.findByModeleStartingWithIgnoreCase(modele);
    }

    @Override
    public List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    @Override
    public List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierLessThan(tarif);
    }

    @Override
    public List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif);
    }

    @Override
    public List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut) {
        return vehiculeRepository.findByMarqueIgnoreCaseAndStatut(marque, statut);
    }

    @Override
    public List<Vehicule> findByCategories(Collection<CategorieVehicule> categories) {
        return vehiculeRepository.findByCategorieIn(categories);
    }

    @Override
    public List<Vehicule> findByMarqueAndTarifInferieur(String marque, BigDecimal tarif) {
        return vehiculeRepository.findByMarqueIgnoreCaseAndTarifJournalierLessThan(marque, tarif);
    }

    @Override
    public List<Vehicule> findDisponiblesOrderByTarifAsc() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> findAllOrderByTarifDesc() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }

    @Override
    public List<Vehicule> findByStatut(StatutVehicule statut) {
        return vehiculeRepository.findByStatut(statut);
    }

    @Override
    public List<Vehicule> findByCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> findByAgence(Long agenceId) {
        return vehiculeRepository.findByAgence_IdAgence(agenceId);
    }

    @Override
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesByAgence(idAgence);
    }

    @Override
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeRepository.countVehiculesByAgence();
    }

    @Override
    @Transactional
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = findById(idVehicule);
        Agence nouvelleAgence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", idAgence));

        if (vehicule.getAgence() != null) {
            vehicule.getAgence().getVehicules().remove(vehicule);
        }
        vehicule.setAgence(nouvelleAgence);
        nouvelleAgence.getVehicules().add(vehicule);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findById(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", idEquipement));

        if (!vehicule.getEquipements().contains(equipement)) {
            vehicule.getEquipements().add(equipement);
            equipement.getVehicules().add(vehicule);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findById(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", idEquipement));

        vehicule.getEquipements().remove(equipement);
        equipement.getVehicules().remove(vehicule);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> findDisponibles(LocalDate debut, LocalDate fin,
                                          Collection<StatutReservation> statuts) {
        return vehiculeRepository.findDisponibles(debut, fin, statuts);
    }

    // ---------- Atelier 8 ----------

    @Override
    public List<Vehicule> findByAgenceVille(String ville) {
        return vehiculeRepository.findByAgenceVille(ville);
    }

    @Override
    public Page<Vehicule> findByStatut(StatutVehicule statut, Pageable pageable) {
        return vehiculeRepository.findByStatut(statut, pageable);
    }

    @Override
    public List<Vehicule> findByAgenceVilleAndCategorie(String ville, CategorieVehicule categorie) {
        return vehiculeRepository.findByAgence_VilleAndCategorie(ville, categorie);
    }

    @Override
    public boolean existsByIdAndStatut(Long vehiculeId, StatutVehicule statut) {
        return vehiculeRepository.existsByIdVehiculeAndStatut(vehiculeId, statut);
    }

    @Override
    public long countByStatut(StatutVehicule statut) {
        return vehiculeRepository.countByStatut(statut);
    }

    @Override
    public List<Vehicule> findAllOrderByTarifAsc() {
        return vehiculeRepository.findAllByOrderByTarifJournalierAsc();
    }

    @Override
    public List<Vehicule> rechercherVehiculesDisponibles(String ville, CategorieVehicule categorie,
                                                         LocalDate dateDebut, LocalDate dateFin) {
        return vehiculeRepository.rechercherVehiculesDisponibles(ville, categorie, dateDebut, dateFin);
    }
}
