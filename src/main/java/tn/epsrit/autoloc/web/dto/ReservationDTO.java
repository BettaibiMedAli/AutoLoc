package tn.epsrit.autoloc.web.dto;

import jakarta.validation.constraints.NotNull;
import tn.epsrit.autoloc.domain.enums.StatutReservation;

import java.time.LocalDate;

public record ReservationDTO(Long idReservation, @NotNull LocalDate dateDebut,
                             @NotNull LocalDate dateFin, @NotNull StatutReservation statut,
                             @NotNull Long clientId, @NotNull Long vehiculeId, Long contratId) {}