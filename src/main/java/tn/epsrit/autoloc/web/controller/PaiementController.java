package tn.epsrit.autoloc.web.controller;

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
}
