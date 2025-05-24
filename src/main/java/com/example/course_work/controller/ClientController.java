package com.example.course_work.controller;

import com.example.course_work.dto.UpdateClientDto;
import com.example.course_work.dto.ClientResponse;
import com.example.course_work.dto.RegisterClientRequest;
import com.example.course_work.exception.ClientNotFoundException;
import com.example.course_work.model.Client;
import com.example.course_work.service.impl.ClientService;
import com.example.course_work.service.impl.ClubCardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/clients")
@Tag(name = "Клиенты", description = "Взаимодействие с пользователями")
public class ClientController {

    private final ClientService clientService;

    @Autowired
    public ClientController(ClientService clientService, ClubCardService clubCardService) {
        this.clientService = clientService;
    }

    @Operation(summary = "Получить всех клиентов")
    @GetMapping("/")
    public ResponseEntity<List<ClientResponse>> getAllClients() {
        List<Client> clients = clientService.findAll();
        List<ClientResponse> clientsDto = clients.stream()
                .map(clientService::clientToClientResponse).toList();
        return ResponseEntity.ok(clientsDto);
    }

    @Operation(summary = "Получить клиента по id")
    @GetMapping("/{id}")
    public ResponseEntity<ClientResponse> getClient(@PathVariable
            @Parameter(description = "Id клиента") Long id) {
        Optional<Client> clientOptional = Optional.ofNullable(clientService.findById(id));
        return clientOptional.map(client -> ResponseEntity.ok(
                clientService.clientToClientResponse(client)
        )).orElseThrow(() ->
                new ClientNotFoundException(id));
    }

    @Operation(summary = "Получить всех клиентов у которых не осталось посещений")
    @GetMapping("/has-zero-sessions")
    public ResponseEntity<List<ClientResponse>> getClientsWithZeroSessions() {
        List<Client> clients = clientService.findClientsWithZeroSessions();
        List<ClientResponse> clientsDto = clients.stream()
                .map(clientService::clientToClientResponse).toList();
        return ResponseEntity.ok(clientsDto);
    }

    @Operation(summary = "Регистрация клиента",
            description = "Создает нового пользователя и клубную карту привязанную к нему")
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public ClientResponse registerClient(@Valid @RequestBody RegisterClientRequest registerClientRequest) {
        return clientService.createClient(registerClientRequest);
    }

    @Operation(summary = "Обновить ифнормацию о клиенте")
    @PutMapping("/{id}")
    public ClientResponse updateClient(@PathVariable Long id, @Valid @RequestBody UpdateClientDto updateUpdateClientDto) {
        return clientService.clientToClientResponse(clientService.update(
                id, updateUpdateClientDto));
    }

    @Operation(summary = "Удалить информацию о клиенте")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteClient(@PathVariable Long id) {
        clientService.deleteById(id);
    }
}
