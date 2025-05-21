package com.example.course_work.service.impl;

import com.example.course_work.dto.ClientRequest;
import com.example.course_work.dto.ClientResponse;
import com.example.course_work.exception.ClubCardNotFoundException;
import com.example.course_work.model.Client;
import com.example.course_work.model.ClubCard;
import com.example.course_work.repository.ClientRepository;
import com.example.course_work.repository.ClubCardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {

    private final ClientRepository clientRepository;
    private final ClubCardRepository clubCardRepository;

    @Autowired
    public ClientService(ClientRepository clientRepository, ClubCardRepository
            clubCardRepository){
        this.clientRepository = clientRepository;
        this.clubCardRepository = clubCardRepository;
    }

    public List<Client> findAll(){return clientRepository.findAll();}

    public Client findById(Long id){return clientRepository.findById(id).orElse(null);}

    public Client save(Client client){return clientRepository.save(client);}

    public Client update(Long id, ClientRequest updatedClientRequest){
        if (!clientRepository.existsById(id)){
            throw new IllegalArgumentException("Client not found with id: " + id);
        }
        Client client = clientRequestToClient(updatedClientRequest);
        client.setClientId(id);
        return clientRepository.save(client);
    }

    public void deleteById(Long id){clientRepository.deleteById(id);}

    public List<Client> findClientsWithZeroSessions(){return clientRepository.findClientsWithZeroSessions();}

    public Client clientResponseToClient(ClientResponse clientResponse){
        Optional<ClubCard> optionalClubCard = clubCardRepository
                .findById(clientResponse.getClubCardId());
        return optionalClubCard.map((x) -> {
            Client client = new Client();
            client.setFirstName(clientResponse.getFirstName());
            client.setLastName(clientResponse.getLastName());
            client.setPatronymic(clientResponse.getPatronymic());
            client.setEmail(clientResponse.getEmail());
            client.setPhoneNumber(clientResponse.getPhoneNumber());
            client.setBirthDate(clientResponse.getBirthDate());
            client.setClubCard(x);
            return client;
        }).orElseThrow(() ->
                new ClubCardNotFoundException(clientResponse.getClubCardId()));
    }

    public ClientResponse clientToClientResponse(Client client){
        return new ClientResponse(client.getFirstName()
        , client.getLastName(), client.getPatronymic(), client.getEmail()
        , client.getPhoneNumber(), client.getBirthDate(), client.getClubCard().getClubCardId());
    }

    public Client clientRequestToClient(ClientRequest clientRequest){
        Optional<ClubCard> optionalClubCard = clubCardRepository
                .findById(clientRequest.getClubCardId());
        return optionalClubCard.map((clubCard) -> {
            Client client = new Client();
            client.setFirstName(clientRequest.getFirstName());
            client.setLastName(clientRequest.getLastName());
            client.setPatronymic(clientRequest.getPatronymic());
            client.setEmail(clientRequest.getEmail());
            client.setPhoneNumber(clientRequest.getPhoneNumber());
            client.setBirthDate(clientRequest.getBirthDate());
            client.setClubCard(clubCard);
            return client;
        }).orElseThrow(() ->
                new ClubCardNotFoundException(clientRequest.getClubCardId()));
    }
}
