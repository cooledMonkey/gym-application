package com.example.course_work.service.impl;

import com.example.course_work.dto.ClientResponse;
import com.example.course_work.dto.RegisterClientRequest;
import com.example.course_work.dto.UpdateClientDto;
import com.example.course_work.exception.ClientNotFoundException;
import com.example.course_work.exception.MembershipNotFoundException;
import com.example.course_work.model.Client;
import com.example.course_work.model.ClubCard;
import com.example.course_work.model.Membership;
import com.example.course_work.repository.ClientRepository;
import com.example.course_work.repository.ClubCardRepository;
import com.example.course_work.repository.MembershipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {

    private final ClientRepository clientRepository;
    private final ClubCardRepository clubCardRepository;
    private final MembershipRepository membershipRepository;

    @Autowired
    public ClientService(ClientRepository clientRepository, ClubCardRepository
            clubCardRepository, MembershipRepository membershipRepository) {
        this.clientRepository = clientRepository;
        this.clubCardRepository = clubCardRepository;
        this.membershipRepository = membershipRepository;
    }

    public List<ClientResponse> findAll() {
        return clientRepository.findAll().stream().map(this::clientToClientResponse).toList();
    }

    public ClientResponse findById(Long id) {
        Client client = clientRepository.findById(id).orElseThrow(() -> new ClientNotFoundException(id));
        return clientToClientResponse(client);
    }

    public ClientResponse createClient(RegisterClientRequest registerClientRequest) {
        Long membershipId = registerClientRequest.getMembershipId();
        Optional<Membership> optionalMembership = membershipRepository.findById(membershipId);
        ClubCard clubCardForClient = optionalMembership.map(membership -> {
            ClubCard clubCard = new ClubCard();
            clubCard.setMembership(membership);
            clubCard.setPersonalDiscount(0F);
            clubCard.setSessionsLeft(membership.getSessionsNumber());
            return clubCardRepository.save(clubCard);
        }).orElseThrow(() -> new MembershipNotFoundException(membershipId));
        Client client = new Client();
        client.setFirstName(registerClientRequest.getFirstName());
        client.setLastName(registerClientRequest.getLastName());
        client.setPatronymic(registerClientRequest.getPatronymic());
        client.setEmail(registerClientRequest.getEmail());
        client.setPhoneNumber(registerClientRequest.getPhoneNumber());
        client.setBirthDate(registerClientRequest.getBirthDate());
        client.setClubCard(clubCardForClient);
        return clientToClientResponse(clientRepository.save(client));
    }

    public ClientResponse update(Long id, UpdateClientDto updatedUpdateClientDto) {
        if (!clientRepository.existsById(id)) {
            throw new IllegalArgumentException("Client not found with id: " + id);
        }
        Client client = clientRepository.findById(id).orElseThrow(() -> new ClientNotFoundException(id));
        client.setFirstName(updatedUpdateClientDto.getFirstName());
        client.setLastName(updatedUpdateClientDto.getLastName());
        client.setPatronymic(updatedUpdateClientDto.getPatronymic());
        client.setEmail(updatedUpdateClientDto.getEmail());
        client.setPhoneNumber(updatedUpdateClientDto.getPhoneNumber());
        client.setBirthDate(updatedUpdateClientDto.getBirthDate());
        return clientToClientResponse(clientRepository.save(client));
    }

    public void deleteById(Long id) {
        clientRepository.deleteById(id);
    }

    public List<ClientResponse> findClientsWithZeroSessions() {
        return clientRepository.findClientsWithZeroSessions().stream().map(this::clientToClientResponse).toList();
    }

    public ClientResponse clientToClientResponse(Client client) {
        return new ClientResponse(client.getFirstName()
                , client.getLastName(), client.getPatronymic(), client.getEmail()
                , client.getPhoneNumber(), client.getBirthDate(), client.getClubCard().getClubCardId());
    }
}
