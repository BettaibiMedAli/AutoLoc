package tn.epsrit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.epsrit.autoloc.service.IReservationService;
import tn.epsrit.autoloc.web.dto.ReservationDTO;
import tn.epsrit.autoloc.web.mapper.ReservationMapper;

import java.util.List;

@Tag(name = "Reservations", description = "Gestion des réservations")
@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;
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
}
