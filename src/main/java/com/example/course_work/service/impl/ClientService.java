package com.example.course_work.service.impl;

import com.example.course_work.model.Client;
import com.example.course_work.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    @Autowired
    public ClientService(ClientRepository clientRepository){this.clientRepository = clientRepository;}

    public List<Client> findAll(){
        return clientRepository.findAll();
    }

    public Client findById(Long id){
        return clientRepository.findById(id).orElse(null);
    }

    public Client save(Client client){
        return clientRepository.save(client);
    }

    public Client update(Long id, Client updatedClient){
        if (!clientRepository.existsById(id)){
            throw new IllegalArgumentException("Client not found with id: " + id);
        }
        updatedClient.setClientId(id);
        return clientRepository.save(updatedClient);
    }

    public void deleteById(Long id){
        clientRepository.deleteById(id);
    }

    public List<Client> findClientsWithZeroSessions(){
        return clientRepository.findClientsWithZeroSessions();
    }
}
