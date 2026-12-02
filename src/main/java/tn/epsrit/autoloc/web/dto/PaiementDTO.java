package tn.epsrit.autoloc.web.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import tn.epsrit.autoloc.domain.enums.ModelPaiement;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PaiementDTO(Long idPaiement, @NotNull @Positive BigDecimal montant,
                          @NotNull LocalDate datePaiement,
                          @NotNull ModelPaiement modelPaiement, @NotNull Long contratId) {}