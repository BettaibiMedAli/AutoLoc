package tn.epsrit.autoloc.web.controller;

import tn.epsrit.autoloc.domain.enums.RoleEmploye;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.epsrit.autoloc.service.IEmployeService;
import tn.epsrit.autoloc.web.dto.EmployeDTO;
import tn.epsrit.autoloc.web.mapper.EmployeMapper;

import java.util.List;

@Tag(name = "Employes", description = "Gestion des employés")
@RestController
@RequestMapping("/employes")
@RequiredArgsConstructor
public class EmployeController {

    private final IEmployeService employeService;
    private final EmployeMapper employeMapper;

    @GetMapping
    @Operation(summary = "Consulter tous les employés")
    public List<EmployeDTO> findAll() {
        return employeMapper.toDtoList(employeService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un employé par son ID")
    public EmployeDTO findById(@PathVariable Long id) {
        return employeMapper.toDto(employeService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un employé")
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeDTO create(@Valid @RequestBody EmployeDTO dto) {
        return employeMapper.toDto(employeService.create(employeMapper.toEntity(dto)));
    }

    @PutMapping
    @Operation(summary = "Modifier un employé")
    @ResponseStatus(HttpStatus.OK)
    public EmployeDTO update(@Valid @RequestBody EmployeDTO dto) {
        return employeMapper.toDto(employeService.update(employeMapper.toEntity(dto)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un employé")
    public void delete(@PathVariable Long id) {
        employeService.delete(id);
    }

    // ---------- Atelier 8 ----------

    @GetMapping("/agence-nom")
    @Operation(summary = "Lister les employés d'une agence par son nom")
    public List<EmployeDTO> findByAgenceNom(@RequestParam String nomAgence) {
        return employeMapper.toDtoList(employeService.findByAgenceNom(nomAgence));
    }

    @GetMapping("/agence/{agenceId}/role/{role}")
    @Operation(summary = "Lister les employés d'une agence selon leur rôle")
    public List<EmployeDTO> findByAgenceAndRole(@PathVariable Long agenceId, @PathVariable RoleEmploye role) {
        return employeMapper.toDtoList(employeService.findByAgenceAndRole(agenceId, role));
    }

    @GetMapping("/nom")
    @Operation(summary = "Rechercher les employés dont le nom contient un texte")
    public List<EmployeDTO> findByNomContaining(@RequestParam String nom) {
        return employeMapper.toDtoList(employeService.findByNomContaining(nom));
    }
}
