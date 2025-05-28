package com.example.course_work.service.impl;

import com.example.course_work.dto.ClientResponse;
import com.example.course_work.dto.RegisterClientRequest;
import com.example.course_work.dto.UpdateClientDto;
import com.example.course_work.exception.ClientNotFoundException;
import com.example.course_work.model.Client;
import com.example.course_work.model.ClubCard;
import com.example.course_work.model.Membership;
import com.example.course_work.repository.ClientRepository;
import com.example.course_work.repository.ClubCardRepository;
import com.example.course_work.repository.MembershipRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith({MockitoExtension.class})
class ClientServiceImplTest {

    @InjectMocks
    private ClientServiceImpl clientService;

    @Mock
    private ClientRepository clientRepository;

    @Mock
    private ClubCardRepository clubCardRepository;

    @Mock
    private MembershipRepository membershipRepository;

    @Test
    void testFindAll() {
        Long id = 1L;
        List<ClientResponse> clientResponse = List.of(new ClientResponse("Зина", "Демешкина",
                "", "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), id));
        ClubCard clubCard = new ClubCard();
        clubCard.setClubCardId(id);
        Client client = new Client(id, "Зина", "Демешкина", "",
                "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), clubCard);
        when(clientRepository.findAll()).thenReturn(List.of(client));
        assertEquals(clientResponse, clientService.findAll());
        verify(clientRepository, times(1)).findAll();
    }

    @Test
    void testFindById() {
        Long id = 1L;
        ClientResponse clientResponse = new ClientResponse("Зина", "Демешкина",
                "", "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), id);
        ClubCard clubCard = new ClubCard();
        clubCard.setClubCardId(id);
        Client client = new Client(id, "Зина", "Демешкина", "",
                "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), clubCard);
        when(clientRepository.findById(id)).thenReturn(Optional.of(client));
        assertEquals(clientResponse, clientService.findById(id));
        verify(clientRepository, times(1)).findById(id);
    }

    @Test
    void testFindByIdIfNotExist() {
        Long id = 1L;
        ClubCard clubCard = new ClubCard();
        clubCard.setClubCardId(id);
        when(clientRepository.findById(id)).thenReturn(Optional.empty());
        assertThrows(ClientNotFoundException.class, () -> clientService.findById(id));
        verify(clientRepository, times(1)).findById(id);
    }

    @Test
    void testCreateClient() {
        Long id = 1L;
        ClientResponse clientResponse = new ClientResponse("Зина", "Демешкина",
                "", "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), id);
        Membership membership = new Membership();
        membership.setMembershipId(id);
        ClubCard clubCard = new ClubCard();
        clubCard.setClubCardId(id);
        clubCard.setMembership(membership);
        ClubCard clubCardToSave = new ClubCard();
        clubCardToSave.setMembership(membership);
        Client client = new Client(id, "Зина", "Демешкина", "",
                "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), clubCard);
        Client clientToSave = new Client("Зина", "Демешкина", "",
                "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), clubCard);
        RegisterClientRequest registerClientRequest = new RegisterClientRequest("Зина", "Демешкина",
                "", "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), id);

        when(membershipRepository.findById(id)).thenReturn(Optional.of(membership));
        when(clubCardRepository.save(clubCardToSave)).thenReturn(clubCard);
        when(clientRepository.save(clientToSave)).thenReturn(client);

        assertEquals(clientResponse, clientService.createClient(registerClientRequest));
        verify(clientRepository, times(1)).save(clientToSave);
        verify(clubCardRepository, times(1)).save(clubCardToSave);
    }

    @Test
    void testUpdate() {
        Long id = 1L;
        ClientResponse clientResponse = new ClientResponse("Зина", "Демешкина",
                "", "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), id);
        ClubCard clubCard = new ClubCard();
        clubCard.setClubCardId(id);
        Client client = new Client(id, "Зина", "Демешкина", "",
                "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), clubCard);
        UpdateClientDto updateClientDto = new UpdateClientDto("Зина", "Демешкина",
                "", "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30));
        when(clientRepository.save(client)).thenReturn(client);
        when(clientRepository.existsById(id)).thenReturn(true);
        when(clientRepository.findById(id)).thenReturn(Optional.of(client));
        assertEquals(clientResponse, clientService.update(id, updateClientDto));
        verify(clientRepository, times(1)).save(client);
    }

    @Test
    void testUpdateIfClientNotExist() {
        Long id = 1L;
        ClubCard clubCard = new ClubCard();
        clubCard.setClubCardId(id);
        Client client = new Client(id, "Зина", "Демешкина", "",
                "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), clubCard);
        UpdateClientDto updateClientDto = new UpdateClientDto("Зина", "Демешкина",
                "", "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30));
        when(clientRepository.existsById(id)).thenReturn(false);
        assertThrows(ClientNotFoundException.class, () -> clientService.update(id, updateClientDto));
        verify(clientRepository, times(0)).save(client);
    }

    @Test
    void testDeleteById() {
        Long id = 1L;
        doNothing().when(clientRepository).deleteById(id);
        clientService.deleteById(id);
        verify(clientRepository, times(1)).deleteById(id);
    }
}