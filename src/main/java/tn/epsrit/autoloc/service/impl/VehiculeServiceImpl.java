
package tn.epsrit.autoloc.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import tn.epsrit.autoloc.domain.enums.Agence;
import tn.epsrit.autoloc.domain.enums.Equipement;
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


}
