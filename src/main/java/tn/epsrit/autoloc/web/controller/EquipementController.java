package tn.epsrit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.epsrit.autoloc.service.IEquipementService;
import tn.epsrit.autoloc.web.dto.EquipementDTO;
import tn.epsrit.autoloc.web.mapper.EquipementMapper;

import java.util.List;

@Tag(name = "Equipements", description = "Gestion des équipements")
@RestController
@RequestMapping("/equipements")
@RequiredArgsConstructor
public class EquipementController {

    private final IEquipementService equipementService;
    private final EquipementMapper equipementMapper;

    @GetMapping
    @Operation(summary = "Consulter tous les équipements")
    public List<EquipementDTO> findAll() {
        return equipementMapper.toDtoList(equipementService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un équipement par son ID")
    public EquipementDTO findById(@PathVariable Long id) {
        return equipementMapper.toDto(equipementService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un équipement")
    @ResponseStatus(HttpStatus.CREATED)
    public EquipementDTO create(@Valid @RequestBody EquipementDTO dto) {
        return equipementMapper.toDto(equipementService.create(equipementMapper.toEntity(dto)));
    }

    @PutMapping
    @Operation(summary = "Modifier un équipement")
    @ResponseStatus(HttpStatus.OK)
    public EquipementDTO update(@Valid @RequestBody EquipementDTO dto) {
        return equipementMapper.toDto(equipementService.update(equipementMapper.toEntity(dto)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un équipement")
    public void delete(@PathVariable Long id) {
        equipementService.delete(id);
    }
}
