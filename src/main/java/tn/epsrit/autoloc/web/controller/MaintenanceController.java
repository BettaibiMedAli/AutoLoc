package tn.epsrit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.epsrit.autoloc.service.IMaintenanceService;
import tn.epsrit.autoloc.web.dto.MaintenanceDTO;
import tn.epsrit.autoloc.web.mapper.MaintenanceMapper;

import java.util.List;

@Tag(name = "Maintenances", description = "Gestion des maintenances")
@RestController
@RequestMapping("/maintenances")
@RequiredArgsConstructor
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;
    private final MaintenanceMapper maintenanceMapper;

    @GetMapping
    @Operation(summary = "Consulter toutes les maintenances")
    public List<MaintenanceDTO> findAll() {
        return maintenanceMapper.toDtoList(maintenanceService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter une maintenance par son ID")
    public MaintenanceDTO findById(@PathVariable Long id) {
        return maintenanceMapper.toDto(maintenanceService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Créer une maintenance")
    @ResponseStatus(HttpStatus.CREATED)
    public MaintenanceDTO create(@Valid @RequestBody MaintenanceDTO dto) {
        return maintenanceMapper.toDto(maintenanceService.create(maintenanceMapper.toEntity(dto)));
    }

    @PutMapping
    @Operation(summary = "Modifier une maintenance")
    @ResponseStatus(HttpStatus.OK)
    public MaintenanceDTO update(@Valid @RequestBody MaintenanceDTO dto) {
        return maintenanceMapper.toDto(maintenanceService.update(maintenanceMapper.toEntity(dto)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une maintenance")
    public void delete(@PathVariable Long id) {
        maintenanceService.delete(id);
    }
}
