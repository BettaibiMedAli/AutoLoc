package tn.epsrit.autoloc.web.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.epsrit.autoloc.domain.enums.CategorieVehicule;
import tn.epsrit.autoloc.domain.enums.StatutReservation;
import tn.epsrit.autoloc.domain.enums.StatutVehicule;
import tn.epsrit.autoloc.service.IVehiculeService;
import tn.epsrit.autoloc.web.dto.VehiculeDTO;
import tn.epsrit.autoloc.web.dto.VehiculesParAgenceDTO;
import tn.epsrit.autoloc.web.mapper.VehiculeMapper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

@Tag(name = "Vehicules", description = "Gestion des véhicules")
@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;
    private final VehiculeMapper vehiculeMapper;

    @GetMapping
    @Operation(summary = "Consulter tous les véhicules")
    public List<VehiculeDTO> findAll() {
        return vehiculeMapper.toDtoList(vehiculeService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un véhicule par son ID")
    public VehiculeDTO findById(@PathVariable Long id) {
        return vehiculeMapper.toDto(vehiculeService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un véhicule")
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDTO create(@Valid @RequestBody VehiculeDTO dto) {
        return vehiculeMapper.toDto(vehiculeService.create(vehiculeMapper.toEntity(dto)));
    }

    @PutMapping
    @Operation(summary = "Modifier un véhicule")
    @ResponseStatus(HttpStatus.OK)
    public VehiculeDTO update(@Valid @RequestBody VehiculeDTO dto) {
        return vehiculeMapper.toDto(vehiculeService.update(vehiculeMapper.toEntity(dto)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un véhicule")
    public void delete(@PathVariable Long id) {
        vehiculeService.delete(id);
    }

    // ---------- requêtes JPQL / dérivées ----------

    @GetMapping("/immatriculation/{immatriculation}")
    @Operation(summary = "Rechercher un véhicule par immatriculation")
    public VehiculeDTO findByImmatriculation(@PathVariable String immatriculation) {
        return vehiculeMapper.toDto(vehiculeService.findByImmatriculation(immatriculation));
    }

    @GetMapping("/marque/{marque}")
    @Operation(summary = "Rechercher les véhicules par marque")
    public List<VehiculeDTO> findByMarque(@PathVariable String marque) {
        return vehiculeMapper.toDtoList(vehiculeService.findByMarque(marque));
    }

    @GetMapping("/marques/contient/{texte}")
    @Operation(summary = "Rechercher les véhicules dont la marque contient un texte")
    public List<VehiculeDTO> findByMarqueContaining(@PathVariable String texte) {
        return vehiculeMapper.toDtoList(vehiculeService.findByMarqueContaining(texte));
    }

    @GetMapping("/modeles/commencent-par/{texte}")
    @Operation(summary = "Rechercher les véhicules dont le modèle commence par un texte")
    public List<VehiculeDTO> findByModeleStartingWith(@PathVariable String texte) {
        return vehiculeMapper.toDtoList(vehiculeService.findByModeleStartingWith(texte));
    }

    @GetMapping("/tarif/superieur")
    @Operation(summary = "Rechercher les véhicules dont le tarif dépasse un montant")
    public List<VehiculeDTO> findByTarifSuperieur(@RequestParam BigDecimal montant) {
        return vehiculeMapper.toDtoList(vehiculeService.findByTarifJournalierGreaterThan(montant));
    }

    @GetMapping("/tarif/inferieur")
    @Operation(summary = "Rechercher les véhicules dont le tarif est inférieur à un montant")
    public List<VehiculeDTO> findByTarifInferieur(@RequestParam BigDecimal montant) {
        return vehiculeMapper.toDtoList(vehiculeService.findByTarifJournalierLessThan(montant));
    }

    @GetMapping("/tarif/superieur-ou-egal")
    @Operation(summary = "Rechercher les véhicules dont le tarif atteint un montant")
    public List<VehiculeDTO> findByTarifSuperieurOuEgal(@RequestParam BigDecimal montant) {
        return vehiculeMapper.toDtoList(vehiculeService.findByTarifJournalierGreaterThanEqual(montant));
    }

    @GetMapping("/marque/{marque}/disponibles")
    @Operation(summary = "Rechercher une marque parmi les véhicules disponibles")
    public List<VehiculeDTO> findDisponiblesByMarque(@PathVariable String marque) {
        return vehiculeMapper.toDtoList(
                vehiculeService.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE));
    }

    @GetMapping("/categories/suv-ou-berline")
    @Operation(summary = "Rechercher les SUV ou les berlines")
    public List<VehiculeDTO> findSuvOrBerline() {
        Collection<CategorieVehicule> categories = List.of(
                CategorieVehicule.SUV, CategorieVehicule.BERLINE);
        return vehiculeMapper.toDtoList(vehiculeService.findByCategories(categories));
    }

    @GetMapping("/marque/{marque}/tarif-inferieur")
    @Operation(summary = "Rechercher une marque sous un tarif donné")
    public List<VehiculeDTO> findByMarqueAndTarifInferieur(@PathVariable String marque,
                                                           @RequestParam BigDecimal montant) {
        return vehiculeMapper.toDtoList(vehiculeService.findByMarqueAndTarifInferieur(marque, montant));
    }

    @GetMapping("/tri/disponibles/tarif-croissant")
    @Operation(summary = "Lister les véhicules disponibles par tarif croissant")
    public List<VehiculeDTO> findDisponiblesOrderByTarifAsc() {
        return vehiculeMapper.toDtoList(vehiculeService.findDisponiblesOrderByTarifAsc());
    }

    @GetMapping("/tri/tarif-decroissant")
    @Operation(summary = "Lister les véhicules par tarif décroissant")
    public List<VehiculeDTO> findAllOrderByTarifDesc() {
        return vehiculeMapper.toDtoList(vehiculeService.findAllOrderByTarifDesc());
    }

    @GetMapping("/categorie/{categorie}")
    @Operation(summary = "Rechercher les véhicules par catégorie")
    public List<VehiculeDTO> findByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeMapper.toDtoList(vehiculeService.findByCategorie(categorie));
    }

    @GetMapping("/statut/{statut}")
    @Operation(summary = "Rechercher les véhicules par statut")
    public List<VehiculeDTO> findByStatut(@PathVariable StatutVehicule statut) {
        return vehiculeMapper.toDtoList(vehiculeService.findByStatut(statut));
    }

    @GetMapping("/agence/{idAgence}")
    @Operation(summary = "Lister les véhicules d'une agence")
    public List<VehiculeDTO> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeMapper.toDtoList(vehiculeService.getVehiculesByAgence(idAgence));
    }

    @GetMapping("/statistiques/agences")
    @Operation(summary = "Compter les véhicules par agence")
    public List<VehiculesParAgenceDTO> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence().stream()
                .map(row -> new VehiculesParAgenceDTO(
                        (Long) row[0], (String) row[1], (Long) row[2]))
                .toList();
    }

    @GetMapping("/disponibles")
    @Operation(summary = "Lister les véhicules (hors maintenance) libres sur une période")
    public List<VehiculeDTO> findDisponibles(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return vehiculeMapper.toDtoList(vehiculeService.findDisponibles(debut, fin,
                List.of(StatutReservation.EN_ATTENTE, StatutReservation.CONFIRMEE)));
    }

    @PatchMapping("/{idVehicule}/agence/{idAgence}")
    @Operation(summary = "Affecter un véhicule à une agence")
    public VehiculeDTO affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeMapper.toDto(vehiculeService.affecterVehicule(idVehicule, idAgence));
    }

    @PatchMapping("/{idVehicule}/equipements/{idEquipement}")
    @Operation(summary = "Affecter un équipement à un véhicule")
    public VehiculeDTO affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeMapper.toDto(vehiculeService.affecterEquipement(idVehicule, idEquipement));
    }

    @DeleteMapping("/{idVehicule}/equipements/{idEquipement}")
    @Operation(summary = "Désaffecter un équipement d'un véhicule")
    public VehiculeDTO desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeMapper.toDto(vehiculeService.desaffecterEquipement(idVehicule, idEquipement));
    }

    // ---------- Atelier 8 ----------

    @GetMapping("/ville")
    @Operation(summary = "Lister les véhicules des agences d'une ville")
    public List<VehiculeDTO> findByAgenceVille(@RequestParam String ville) {
        return vehiculeMapper.toDtoList(vehiculeService.findByAgenceVille(ville));
    }

    @GetMapping({"/statut", "/recherche/statut"})
    @Operation(summary = "Lister les véhicules d'un statut avec pagination")
    public Page<VehiculeDTO> findByStatutPage(@RequestParam StatutVehicule statut,
                                              @RequestParam(defaultValue = "0") int page,
                                              @RequestParam(defaultValue = "5") int size) {
        return vehiculeService.findByStatut(statut, PageRequest.of(page, size))
                .map(vehiculeMapper::toDto);
    }

    @GetMapping("/recherche")
    @Operation(summary = "Rechercher les véhicules par ville et catégorie")
    public List<VehiculeDTO> findByVilleAndCategorie(@RequestParam String ville,
                                                     @RequestParam CategorieVehicule categorie) {
        return vehiculeMapper.toDtoList(vehiculeService.findByAgenceVilleAndCategorie(ville, categorie));
    }

    @GetMapping("/{idVehicule}/statut-est/{statut}")
    @Operation(summary = "Vérifier le statut d'un véhicule identifié")
    public boolean existsByIdAndStatut(@PathVariable Long idVehicule, @PathVariable StatutVehicule statut) {
        return vehiculeService.existsByIdAndStatut(idVehicule, statut);
    }

    @GetMapping("/statut/{statut}/count")
    @Operation(summary = "Compter les véhicules par statut")
    public long countByStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.countByStatut(statut);
    }

    @GetMapping("/tri/tarif-croissant")
    @Operation(summary = "Lister les véhicules par tarif croissant")
    public List<VehiculeDTO> findAllOrderByTarifAsc() {
        return vehiculeMapper.toDtoList(vehiculeService.findAllOrderByTarifAsc());
    }

    @GetMapping("/disponibles/recherche")
    @Operation(summary = "Rechercher les véhicules disponibles par ville, catégorie et période (JPQL)")
    public List<VehiculeDTO> rechercherDisponibles(
            @RequestParam String ville,
            @RequestParam CategorieVehicule categorie,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin) {
        return vehiculeMapper.toDtoList(
                vehiculeService.rechercherVehiculesDisponibles(ville, categorie, dateDebut, dateFin));
    }
}
