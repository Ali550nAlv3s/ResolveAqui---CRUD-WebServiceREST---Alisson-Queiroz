package com.tads.clientes.infrastructure.controller;

import com.tads.clientes.domain.applicationservice.ClientService;
import com.tads.clientes.domain.entity.Client;
import com.tads.clientes.infrastructure.dto.ClientDTO;
import com.tads.clientes.infrastructure.dto.SaveClientDataDTO;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

import static com.tads.clientes.infrastructure.constant.RestConstants.PATH_CLIENTS;

@RestController
@RequestMapping(PATH_CLIENTS)
@AllArgsConstructor
public class ClientRestResource {

    private final ClientService clientService;

    @GetMapping
    public ResponseEntity<Page<ClientDTO>> findAll(
            @RequestParam(value = "page", defaultValue = "0") Integer page,
            @RequestParam(value = "linesPerPage", defaultValue = "12") Integer linesPerPage,
            @RequestParam(value = "direction", defaultValue = "ASC") String direction,
            @RequestParam(value = "orderBy", defaultValue = "name") String orderBy){

        PageRequest pageRequest = PageRequest.of(page, linesPerPage, Sort.Direction.valueOf(direction), orderBy);
        Page<Client> clients = clientService.findAll(pageRequest);
        return ResponseEntity.ok(clients.map(ClientDTO::create));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClientDTO> findById(@PathVariable Long id){
        Client client = clientService.findById(id);
        return ResponseEntity.ok(ClientDTO.create(client));
    }

    @PostMapping
    public ResponseEntity<ClientDTO> createClient(@RequestBody SaveClientDataDTO saveClientDataDTO){
        Client client = clientService.createClient(saveClientDataDTO);
        return ResponseEntity.created(URI.create(PATH_CLIENTS + "/" + client.getId())).body(ClientDTO.create(client));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClientDTO> updateClient(@PathVariable Long id, @RequestBody SaveClientDataDTO saveClientDataDTO){
        Client client = clientService.updateClient(id, saveClientDataDTO);
        return ResponseEntity.ok(ClientDTO.create(client));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClient(@PathVariable Long id){
        clientService.deleteClient(id);
        return ResponseEntity.noContent().build();
    }
}
