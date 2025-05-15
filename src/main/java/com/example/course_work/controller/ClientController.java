package com.example.course_work.controller;

import com.example.course_work.dto.ClientDto;
import com.example.course_work.exeption.ClientNotFoundException;
import com.example.course_work.model.Client;
import com.example.course_work.model.ClubCard;
import com.example.course_work.repository.ClientRepository;
import com.example.course_work.service.impl.ClientService;
import com.example.course_work.service.impl.ClubCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;


//http://127.0.0.1:8081/api/clients/test
@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientService clientService;
    private final ClubCardService clubCardService;

    @Autowired
    public ClientController(ClientService clientService, ClubCardService clubCardService) {
        this.clientService = clientService;
        this.clubCardService = clubCardService;
    }

    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("Hello wold");
    }

    @GetMapping("/")
    public ResponseEntity<List<Client>> getAllClients() {
        List<Client> clients = clientService.findAll();
        return ResponseEntity.ok(clients);
    }

    @GetMapping("/club-card")
    public ResponseEntity<List<ClubCard>> getAllClubCard() {
        List<ClubCard> clients = clubCardService.findAll();
        return ResponseEntity.ok(clients);
    }

    @GetMapping("/has-zero-sessions")
    public ResponseEntity<List<Client>> getClientsWithZeroSessions() {
        List<Client> clients = clientService.findClientsWithZeroSessions();
        return ResponseEntity.ok(clients);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Client> getClient(@PathVariable Long id) {
        Optional<Client> clientOptional = Optional.ofNullable(clientService.findById(id));
        return clientOptional.map(ResponseEntity::ok).orElseThrow(() ->
                new ClientNotFoundException(id));
        //orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client not found"))
    }

    @GetMapping("/club-card/{id}")
    public ResponseEntity<ClubCard> getClubCard(@PathVariable Long id) {
        Optional<ClubCard> clientOptional = Optional.ofNullable(clubCardService.findById(id));
        return clientOptional.map(ResponseEntity::ok).orElseThrow(() ->
                new ClientNotFoundException(id));
        //orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client not found"))
    }

    @PostMapping("/new-client")
    public Client createClient(@RequestBody ClientDto clientDto) {
        System.out.println(clubCardService
                .findById(clientDto.getClubCardId()).getMembership());
        Optional<ClubCard> optionalClubCard = Optional.ofNullable(clubCardService
                .findById(clientDto.getClubCardId()));
        return optionalClubCard.map((x) -> {
            Client client = new Client();
            client.setFirstName(clientDto.getFirstName());
            client.setLastName(clientDto.getLastName());
            client.setPatronymic(clientDto.getPatronymic());
            client.setEmail(clientDto.getEmail());
            client.setPhoneNumber(clientDto.getPhoneNumber());
            client.setBirthDate(clientDto.getBirthDate());
            client.setClubCard(x); // Установить связь
            clientService.save(client);
            return client;
        }).orElseThrow(() -> new ClientNotFoundException(1L));
    }

    public static void main(String[] args) {
        ClientService clientService1 = new ClientService(new ClientRepository() {
            @Override
            public List<Client> findClientsWithZeroSessions() {
                return List.of();
            }

            @Override
            public void flush() {

            }

            @Override
            public <S extends Client> S saveAndFlush(S entity) {
                return null;
            }

            @Override
            public <S extends Client> List<S> saveAllAndFlush(Iterable<S> entities) {
                return List.of();
            }

            @Override
            public void deleteAllInBatch(Iterable<Client> entities) {

            }

            @Override
            public void deleteAllByIdInBatch(Iterable<Long> longs) {

            }

            @Override
            public void deleteAllInBatch() {

            }

            @Override
            public Client getOne(Long aLong) {
                return null;
            }

            @Override
            public Client getById(Long aLong) {
                return null;
            }

            @Override
            public Client getReferenceById(Long aLong) {
                return null;
            }

            @Override
            public <S extends Client> List<S> findAll(Example<S> example) {
                return List.of();
            }

            @Override
            public <S extends Client> List<S> findAll(Example<S> example, Sort sort) {
                return List.of();
            }

            @Override
            public <S extends Client> List<S> saveAll(Iterable<S> entities) {
                return List.of();
            }

            @Override
            public List<Client> findAll() {
                return List.of();
            }

            @Override
            public List<Client> findAllById(Iterable<Long> longs) {
                return List.of();
            }

            @Override
            public <S extends Client> S save(S entity) {
                return null;
            }

            @Override
            public Optional<Client> findById(Long aLong) {
                return Optional.empty();
            }

            @Override
            public boolean existsById(Long aLong) {
                return false;
            }

            @Override
            public long count() {
                return 0;
            }

            @Override
            public void deleteById(Long aLong) {

            }

            @Override
            public void delete(Client entity) {

            }

            @Override
            public void deleteAllById(Iterable<? extends Long> longs) {

            }

            @Override
            public void deleteAll(Iterable<? extends Client> entities) {

            }

            @Override
            public void deleteAll() {

            }

            @Override
            public List<Client> findAll(Sort sort) {
                return List.of();
            }

            @Override
            public Page<Client> findAll(Pageable pageable) {
                return null;
            }

            @Override
            public <S extends Client> Optional<S> findOne(Example<S> example) {
                return Optional.empty();
            }

            @Override
            public <S extends Client> Page<S> findAll(Example<S> example, Pageable pageable) {
                return null;
            }

            @Override
            public <S extends Client> long count(Example<S> example) {
                return 0;
            }

            @Override
            public <S extends Client> boolean exists(Example<S> example) {
                return false;
            }

            @Override
            public <S extends Client, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
                return null;
            }
        });
        clientService1.save(new Client());
    }

    @PutMapping("/{id}")
    public Client updateClient(@PathVariable Long id, @PathVariable Client updatedClient) {
        return clientService.update(id, updatedClient);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteClient(@PathVariable Long id) {
        clientService.deleteById(id);
    }
}
