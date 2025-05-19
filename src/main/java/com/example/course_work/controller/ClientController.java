package com.example.course_work.controller;

import com.example.course_work.dto.ClientResponse;
import com.example.course_work.exception.ClientNotFoundException;
import com.example.course_work.model.Client;
import com.example.course_work.service.impl.ClientService;
import com.example.course_work.service.impl.ClubCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


//http://127.0.0.1:8081/api/clients/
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

    //TODO create client request dto
//    @PostMapping("/")
//    @ResponseStatus(HttpStatus.CREATED)
//    public ClientResponse createClient(@RequestBody ClientResponse clientResponse) {
//        Client addedClient = clientService.clientResponseToClient(clientResponse);
//        return clientService.clientToClientResponse(clientService.save(addedClient));
//    }
//
//    @PutMapping("/{id}")
//    public ClientResponse updateClient(@PathVariable Long id, @RequestBody ClientResponse updateClientResponse) {
//        return clientService.clientToClientResponse(clientService.update(
//                id, clientService.clientResponseToClient(updateClientResponse)));
//    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteClient(@PathVariable Long id) {
        clientService.deleteById(id);
    }
}
