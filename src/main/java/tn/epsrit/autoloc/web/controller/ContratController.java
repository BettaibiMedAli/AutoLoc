package tn.epsrit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.epsrit.autoloc.service.IContratService;
import tn.epsrit.autoloc.web.dto.ContratDTO;
import tn.epsrit.autoloc.web.mapper.ContratMapper;

import java.util.List;

@Tag(name = "Contrats", description = "Gestion des contrats de location")
@RestController
@RequestMapping("/contrats")
@RequiredArgsConstructor
public class ContratController {

    private final IContratService contratService;
    private final ContratMapper contratMapper;

    @GetMapping
    @Operation(summary = "Consulter tous les contrats")
    public List<ContratDTO> findAll() {
        return contratMapper.toDtoList(contratService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un contrat par son ID")
    public ContratDTO findById(@PathVariable Long id) {
        return contratMapper.toDto(contratService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un contrat")
    @ResponseStatus(HttpStatus.CREATED)
    public ContratDTO create(@Valid @RequestBody ContratDTO dto) {
        return contratMapper.toDto(contratService.create(contratMapper.toEntity(dto)));
    }

    @PutMapping
    @Operation(summary = "Modifier un contrat")
    @ResponseStatus(HttpStatus.OK)
    public ContratDTO update(@Valid @RequestBody ContratDTO dto) {
        return contratMapper.toDto(contratService.update(dto.idContrat(), contratMapper.toEntity(dto)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un contrat")
    public void delete(@PathVariable Long id) {
        contratService.deleteById(id);
    }
}
