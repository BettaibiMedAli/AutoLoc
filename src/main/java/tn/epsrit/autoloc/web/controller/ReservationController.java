package tn.epsrit.autoloc.web.controller;

import org.springframework.data.domain.PageRequest;
import tn.epsrit.autoloc.service.IContratService;
import tn.epsrit.autoloc.web.dto.ChiffreAffaireAgenceDTO;
import tn.epsrit.autoloc.web.dto.TopClientDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.epsrit.autoloc.domain.enums.StatutReservation;
import tn.epsrit.autoloc.service.IReservationService;
import tn.epsrit.autoloc.web.dto.ReservationDTO;
import tn.epsrit.autoloc.web.dto.ReservationsParClientDTO;
import tn.epsrit.autoloc.web.mapper.ReservationMapper;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Reservations", description = "Gestion des réservations")
@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;
    private final IContratService contratService;
    private final ReservationMapper reservationMapper;

    @GetMapping
    @Operation(summary = "Consulter toutes les réservations")
    public List<ReservationDTO> findAll() {
        return reservationMapper.toDtoList(reservationService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter une réservation par son ID")
    public ReservationDTO findById(@PathVariable Long id) {
        return reservationMapper.toDto(reservationService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Créer une réservation")
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationDTO create(@Valid @RequestBody ReservationDTO dto) {
        return reservationMapper.toDto(reservationService.create(reservationMapper.toEntity(dto)));
    }

    @PutMapping
    @Operation(summary = "Modifier une réservation")
    @ResponseStatus(HttpStatus.OK)
    public ReservationDTO update(@Valid @RequestBody ReservationDTO dto) {
        return reservationMapper.toDto(reservationService.update(reservationMapper.toEntity(dto)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une réservation")
    public void delete(@PathVariable Long id) {
        reservationService.delete(id);
    }

    // ---------- requêtes JPQL / dérivées ----------

    @PatchMapping("/{id}/statut")
    @Operation(summary = "Faire évoluer le statut d'une réservation")
    public ReservationDTO changerStatut(@PathVariable Long id,
                                        @RequestParam StatutReservation statut) {
        return reservationMapper.toDto(reservationService.changerStatut(id, statut));
    }

    @GetMapping("/date-debut/apres")
    @Operation(summary = "Rechercher les réservations après une date de début")
    public List<ReservationDTO> findByDateDebutAfter(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationMapper.toDtoList(reservationService.findByDateDebutAfter(date));
    }

    @GetMapping("/date-fin/avant")
    @Operation(summary = "Rechercher les réservations avant une date de fin")
    public List<ReservationDTO> findByDateFinBefore(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationMapper.toDtoList(reservationService.findByDateFinBefore(date));
    }

    @GetMapping("/client/{idClient}")
    @Operation(summary = "Lister les réservations d'un client")
    public List<ReservationDTO> getReservationsByClient(@PathVariable Long idClient) {
        return reservationMapper.toDtoList(reservationService.getReservationsByClient(idClient));
    }

    @GetMapping("/statistiques/clients")
    @Operation(summary = "Compter les réservations par client")
    public List<ReservationsParClientDTO> countReservationsByClient() {
        return reservationService.countReservationsByClient().stream()
                .map(row -> new ReservationsParClientDTO(
                        (Long) row[0], (String) row[1], (String) row[2], (Long) row[3]))
                .toList();
    }

    @GetMapping("/chevauchement")
    @Operation(summary = "Vérifier si un véhicule a une réservation EN_ATTENTE/CONFIRMEE sur la période")
    public boolean existsChevauchement(
            @RequestParam Long vehiculeId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return reservationService.existsChevauchement(vehiculeId, debut, fin,
                List.of(StatutReservation.EN_ATTENTE, StatutReservation.CONFIRMEE));
    }

    // ---------- Atelier 8 ----------

    @GetMapping("/date-debut/entre")
    @Operation(summary = "Rechercher les réservations dont le début est entre deux dates")
    public List<ReservationDTO> findByDateDebutBetween(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return reservationMapper.toDtoList(reservationService.findByDateDebutBetween(debut, fin));
    }

    @GetMapping("/date-fin/apres")
    @Operation(summary = "Rechercher les réservations qui se terminent après une date")
    public List<ReservationDTO> findByDateFinAfter(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationMapper.toDtoList(reservationService.findByDateFinAfter(date));
    }

    @GetMapping("/statut/{statut}")
    @Operation(summary = "Rechercher les réservations par statut")
    public List<ReservationDTO> findByStatut(@PathVariable StatutReservation statut) {
        return reservationMapper.toDtoList(reservationService.findByStatut(statut));
    }

    @GetMapping("/statut/{statut}/agence/{agenceId}")
    @Operation(summary = "Rechercher les réservations d'un statut pour les véhicules d'une agence")
    public List<ReservationDTO> findByStatutAndAgence(@PathVariable StatutReservation statut,
                                                      @PathVariable Long agenceId) {
        return reservationMapper.toDtoList(reservationService.findByStatutAndAgence(statut, agenceId));
    }

    @GetMapping("/vehicule/{vehiculeId}/statut/{statut}/existe")
    @Operation(summary = "Vérifier si un véhicule a une réservation avec ce statut")
    public boolean existsByVehiculeAndStatut(@PathVariable Long vehiculeId,
                                             @PathVariable StatutReservation statut) {
        return reservationService.existsByVehiculeAndStatut(vehiculeId, statut);
    }

    @GetMapping("/top-clients")
    @Operation(summary = "Top clients par nombre de réservations")
    public List<TopClientDTO> topClients(@RequestParam(defaultValue = "5") int limit) {
        return reservationService.topClients(PageRequest.of(0, limit));
    }

    @GetMapping({"/chiffre-affaires-agences", "/chiffre-affaires/agences"})
    @Operation(summary = "Chiffre d'affaires (contrats valides) par agence")
    public List<ChiffreAffaireAgenceDTO> chiffreAffaireParAgence() {
        return contratService.chiffreAffaireParAgence();
    }
}
