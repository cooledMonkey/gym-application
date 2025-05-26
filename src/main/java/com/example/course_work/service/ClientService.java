package com.example.course_work.service;

import com.example.course_work.dto.ClientResponse;
import com.example.course_work.dto.RegisterClientRequest;
import com.example.course_work.dto.UpdateClientDto;

import java.util.List;

public interface ClientService {

    List<ClientResponse> findAll();

    ClientResponse findById(Long id);

    ClientResponse createClient(RegisterClientRequest registerClientRequest);

    ClientResponse update(Long id, UpdateClientDto updatedUpdateClientDto);

    void deleteById(Long id);

    List<ClientResponse> findClientsWithZeroSessions();
}
