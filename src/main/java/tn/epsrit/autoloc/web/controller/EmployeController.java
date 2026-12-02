package tn.epsrit.autoloc.web.controller;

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
}
