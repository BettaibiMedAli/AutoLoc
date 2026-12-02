package tn.epsrit.autoloc.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import tn.epsrit.autoloc.domain.enums.CategorieVehicule;
import tn.epsrit.autoloc.domain.enums.StatutReservation;

import java.math.BigDecimal;
import java.util.List;

public record VehiculeDTO(Long idVehicule, @NotBlank String immatriculation,
                          @NotBlank String marque, @NotBlank String modele,
                          @NotNull CategorieVehicule categorie,
                          @NotNull @Positive BigDecimal tarifJournalier,
                          @NotNull StatutReservation statut,
                          @NotNull Long agenceId, List<Long> equipementIds) {}
