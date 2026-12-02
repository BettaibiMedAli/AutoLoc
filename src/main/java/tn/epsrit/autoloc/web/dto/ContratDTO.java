package tn.epsrit.autoloc.web.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ContratDTO(Long idContrat, @NotNull LocalDate dateSignature,
                         @NotNull @Positive BigDecimal montantTotal, @NotNull Boolean valide) {}
