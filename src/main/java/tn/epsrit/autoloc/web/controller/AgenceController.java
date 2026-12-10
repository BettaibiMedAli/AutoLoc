package tn.epsrit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.epsrit.autoloc.service.IAgenceService;
import tn.epsrit.autoloc.web.dto.AgenceDTO;
import tn.epsrit.autoloc.web.mapper.AgenceMapper;

import java.util.List;

@Tag(name = "Agences", description = "Gestion des agences")
@RestController
@RequestMapping("/agences")
@RequiredArgsConstructor
public class AgenceController {

    private final IAgenceService agenceService;
    private final AgenceMapper agenceMapper;

    @GetMapping
    @Operation(summary = "Consulter toutes les agences")
    public List<AgenceDTO> findAll() {
        return agenceMapper.toDtoList(agenceService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter une agence par son ID")
    public AgenceDTO findById(@PathVariable Long id) {
        return agenceMapper.toDto(agenceService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Créer une agence")
    @ResponseStatus(HttpStatus.CREATED)
    public AgenceDTO create(@Valid @RequestBody AgenceDTO dto) {
        return agenceMapper.toDto(agenceService.create(agenceMapper.toEntity(dto)));
    }

    @PutMapping
    @Operation(summary = "Modifier une agence")
    @ResponseStatus(HttpStatus.OK)
    public AgenceDTO update(@Valid @RequestBody AgenceDTO dto) {
        return agenceMapper.toDto(agenceService.update(agenceMapper.toEntity(dto)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une agence")
    public void delete(@PathVariable Long id) {
        agenceService.delete(id);
    }

    // ---------- Atelier 8 ----------

    @GetMapping("/ville")
    @Operation(summary = "Rechercher une agence par ville")
    public AgenceDTO findByVille(@RequestParam String ville) {
        return agenceMapper.toDto(agenceService.findByVille(ville));
    }

    @GetMapping("/nom")
    @Operation(summary = "Rechercher une agence dont le nom contient un texte")
    public AgenceDTO findByNomContaining(@RequestParam String nom) {
        return agenceMapper.toDto(agenceService.findByNomContaining(nom));
    }
}
