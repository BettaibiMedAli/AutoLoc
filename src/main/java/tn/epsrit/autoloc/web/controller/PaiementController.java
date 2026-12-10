package tn.epsrit.autoloc.web.controller;

import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.epsrit.autoloc.service.IPaiementService;
import tn.epsrit.autoloc.web.dto.PaiementDTO;
import tn.epsrit.autoloc.web.mapper.PaiementMapper;

import java.util.List;

@Tag(name = "Paiements", description = "Gestion des paiements")
@RestController
@RequestMapping("/paiements")
@RequiredArgsConstructor
public class PaiementController {

    private final IPaiementService paiementService;
    private final PaiementMapper paiementMapper;

    @GetMapping
    @Operation(summary = "Consulter tous les paiements")
    public List<PaiementDTO> findAll() {
        return paiementMapper.toDtoList(paiementService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un paiement par son ID")
    public PaiementDTO findById(@PathVariable Long id) {
        return paiementMapper.toDto(paiementService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un paiement")
    @ResponseStatus(HttpStatus.CREATED)
    public PaiementDTO create(@Valid @RequestBody PaiementDTO dto) {
        return paiementMapper.toDto(paiementService.create(paiementMapper.toEntity(dto)));
    }

    @PutMapping
    @Operation(summary = "Modifier un paiement")
    @ResponseStatus(HttpStatus.OK)
    public PaiementDTO update(@Valid @RequestBody PaiementDTO dto) {
        return paiementMapper.toDto(paiementService.update(paiementMapper.toEntity(dto)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un paiement")
    public void delete(@PathVariable Long id) {
        paiementService.delete(id);
    }

    // ---------- Atelier 8 ----------

    @GetMapping("/contrat/{contratId}")
    @Operation(summary = "Lister les paiements d'un contrat")
    public List<PaiementDTO> findByContrat(@PathVariable Long contratId) {
        return paiementMapper.toDtoList(paiementService.findByContrat(contratId));
    }

    @GetMapping("/date-entre")
    @Operation(summary = "Lister les paiements entre deux dates")
    public List<PaiementDTO> findByDatePaiementBetween(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return paiementMapper.toDtoList(paiementService.findByDatePaiementBetween(debut, fin));
    }
}
