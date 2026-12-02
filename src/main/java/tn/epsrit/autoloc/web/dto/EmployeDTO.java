package tn.epsrit.autoloc.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import tn.epsrit.autoloc.domain.enums.RoleEmploye;

public record EmployeDTO(Long idEmploye, @NotBlank String nom, @NotBlank String prenom,
                         @NotNull RoleEmploye roleEmploye, @NotNull Long agenceId) {}