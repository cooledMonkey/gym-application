package com.example.course_work.controller;

import com.example.course_work.dto.ClientRequest;
import com.example.course_work.dto.ClientResponse;
import com.example.course_work.dto.RegisterClientRequest;
import com.example.course_work.exception.ClientNotFoundException;
import com.example.course_work.model.Client;
import com.example.course_work.service.impl.ClientService;
import com.example.course_work.service.impl.ClubCardService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientService clientService;

    @Autowired
    public ClientController(ClientService clientService, ClubCardService clubCardService) {
        this.clientService = clientService;
    }

    @GetMapping("/")
    public ResponseEntity<List<ClientResponse>> getAllClients() {
        List<Client> clients = clientService.findAll();
        List<ClientResponse> clientsDto = clients.stream()
                .map(clientService::clientToClientResponse).toList();
        return ResponseEntity.ok(clientsDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClientResponse> getClient(@PathVariable Long id) {
        Optional<Client> clientOptional = Optional.ofNullable(clientService.findById(id));
        return clientOptional.map(client -> ResponseEntity.ok(
                clientService.clientToClientResponse(client)
        )).orElseThrow(() ->
                new ClientNotFoundException(id));
    }

    @GetMapping("/has-zero-sessions")
    public ResponseEntity<List<ClientResponse>> getClientsWithZeroSessions() {
        List<Client> clients = clientService.findClientsWithZeroSessions();
        List<ClientResponse> clientsDto = clients.stream()
                .map(clientService::clientToClientResponse).toList();
        return ResponseEntity.ok(clientsDto);
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public ClientResponse registerClient(@Valid  @RequestBody RegisterClientRequest registerClientRequest) {
        return clientService.createClient(registerClientRequest);
    }

    @PutMapping("/{id}")
    public ClientResponse updateClient(@PathVariable Long id, @Valid @RequestBody ClientRequest updateClientRequest) {
        return clientService.clientToClientResponse(clientService.update(
                id, updateClientRequest));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteClient(@PathVariable Long id) {clientService.deleteById(id);
    }
}
