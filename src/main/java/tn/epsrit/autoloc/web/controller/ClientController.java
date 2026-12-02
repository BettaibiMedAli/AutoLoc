package tn.epsrit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.epsrit.autoloc.service.IClientService;
import tn.epsrit.autoloc.web.dto.ClientDTO;
import tn.epsrit.autoloc.web.mapper.ClientMapper;

import java.util.List;

@Tag(name = "Clients", description = "Gestion des clients")
@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    private final IClientService clientService;
    private final ClientMapper clientMapper;

    @GetMapping
    @Operation(summary = "Consulter tous les clients")
    public List<ClientDTO> findAll() {
        return clientMapper.toDtoList(clientService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un client par son ID")
    public ClientDTO findById(@PathVariable Long id) {
        return clientMapper.toDto(clientService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un client")
    @ResponseStatus(HttpStatus.CREATED)
    public ClientDTO create(@Valid @RequestBody ClientDTO dto) {
        return clientMapper.toDto(clientService.create(clientMapper.toEntity(dto)));
    }

    @PutMapping
    @Operation(summary = "Modifier un client")
    @ResponseStatus(HttpStatus.OK)
    public ClientDTO update(@Valid @RequestBody ClientDTO dto) {
        return clientMapper.toDto(clientService.update(clientMapper.toEntity(dto)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un client")
    public void delete(@PathVariable Long id) {
        clientService.delete(id);
    }
}
