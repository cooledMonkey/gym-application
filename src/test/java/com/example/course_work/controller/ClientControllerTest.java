package com.example.course_work.controller;

import com.example.course_work.dto.ClientResponse;
import com.example.course_work.dto.RegisterClientRequest;
import com.example.course_work.dto.UpdateClientDto;
import com.example.course_work.exception.GlobalExceptionHandler;
import com.example.course_work.service.impl.ClientService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.TimeZone;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@ExtendWith({MockitoExtension.class})
class ClientControllerTest {

    @InjectMocks
    private ClientController clientController;

    @Mock
    private ClientService clientService;

    private final ObjectMapper objectMapper = new ObjectMapper().setTimeZone(TimeZone.getDefault());

    private MockMvc mockMvc;

    @BeforeEach
    public void setUp() {
        mockMvc = standaloneSetup(clientController).setControllerAdvice(new GlobalExceptionHandler()).build();
        objectMapper.registerModule(new JavaTimeModule());
    }

    @Test
    public void testGetAllClients() throws Exception {
        when(clientService.findAll()).thenReturn(List.of(new ClientResponse("Зина", "Демешкина",
                "", "zinakorzina@gmail.com", "79874792176"
                , LocalDate.of(1988, Month.MAY, 30), 1L)));
        mockMvc.perform(get("/api/clients/"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].firstName").value("Зина"))
                .andExpect(jsonPath("$[0].lastName").value("Демешкина"))
                .andExpect(jsonPath("$[0].patronymic").value(""))
                .andExpect(jsonPath("$[0].email").value("zinakorzina@gmail.com"))
                .andExpect(jsonPath("$[0].phoneNumber").value("79874792176"))
                .andExpect(jsonPath("$[0].birthDate").value("1988-05-30"))
                .andExpect(jsonPath("$[0].clubCardId").value("1"));
        verify(clientService, times(1)).findAll();
    }

    @Test
    public void testGetClientById() throws Exception {
        Long id = 1L;
        when(clientService.findById(id)).thenReturn(new ClientResponse("Зина", "Демешкина",
                "", "zinakorzina@gmail.com", "79874792176"
                , LocalDate.of(1988, Month.MAY, 30), 1L));
        mockMvc.perform(get("/api/clients/{id}", id))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("firstName").value("Зина"))
                .andExpect(jsonPath("lastName").value("Демешкина"))
                .andExpect(jsonPath("patronymic").value(""))
                .andExpect(jsonPath("email").value("zinakorzina@gmail.com"))
                .andExpect(jsonPath("phoneNumber").value("79874792176"))
                .andExpect(jsonPath("birthDate").value("1988-05-30"))
                .andExpect(jsonPath("clubCardId").value("1"));
        verify(clientService, times(1)).findById(id);
    }

    @Test
    public void testGetClientsWithZeroSessions() throws Exception {
        when(clientService.findClientsWithZeroSessions())
                .thenReturn(List.of(new ClientResponse("Зина", "Демешкина",
                "", "zinakorzina@gmail.com", "79874792176"
                , LocalDate.of(1988, Month.MAY, 30), 1L)));
        mockMvc.perform(get("/api/clients/has-zero-sessions"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].firstName").value("Зина"))
                .andExpect(jsonPath("$[0].lastName").value("Демешкина"))
                .andExpect(jsonPath("$[0].patronymic").value(""))
                .andExpect(jsonPath("$[0].email").value("zinakorzina@gmail.com"))
                .andExpect(jsonPath("$[0].phoneNumber").value("79874792176"))
                .andExpect(jsonPath("$[0].birthDate").value("1988-05-30"))
                .andExpect(jsonPath("$[0].clubCardId").value("1"));
        verify(clientService, times(1)).findClientsWithZeroSessions();
    }

    @Test
    public void testRegisterClient() throws Exception {
        RegisterClientRequest registerClientRequest = new RegisterClientRequest("Зина", "Демешкина",
                "", "zinakorzina@gmail.com", "79874792176"
                , LocalDate.of(1988, Month.MAY, 30), 1L);
        ClientResponse clientResponse = new ClientResponse("Зина", "Демешкина",
                "", "zinakorzina@gmail.com", "79874792176"
                , LocalDate.of(1988, Month.MAY, 30), 1L);
        when(clientService.createClient(registerClientRequest)).thenReturn(clientResponse);
        mockMvc.perform(post("/api/clients/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(registerClientRequest)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("firstName").value("Зина"))
                .andExpect(jsonPath("lastName").value("Демешкина"))
                .andExpect(jsonPath("patronymic").value(""))
                .andExpect(jsonPath("email").value("zinakorzina@gmail.com"))
                .andExpect(jsonPath("phoneNumber").value("79874792176"))
                .andExpect(jsonPath("birthDate").value("1988-05-30"))
                .andExpect(jsonPath("clubCardId").value("1"));
        verify(clientService, times(1)).createClient(registerClientRequest);
    }

    @Test
    public void testUpdateClient() throws Exception {
        Long id = 1L;
        UpdateClientDto updateClientDto = new UpdateClientDto("Зина", "Демешкина",
                "", "zinakorzina@gmail.com", "79874792176"
                , LocalDate.of(1988, Month.MAY, 30));
        ClientResponse clientResponse = new ClientResponse("Зина", "Демешкина",
                "", "zinakorzina@gmail.com", "79874792176"
                , LocalDate.of(1988, Month.MAY, 30), 1L);
        when(clientService.update(id, updateClientDto)).thenReturn(clientResponse);
        mockMvc.perform(put("/api/clients/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateClientDto)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("firstName").value("Зина"))
                .andExpect(jsonPath("lastName").value("Демешкина"))
                .andExpect(jsonPath("patronymic").value(""))
                .andExpect(jsonPath("email").value("zinakorzina@gmail.com"))
                .andExpect(jsonPath("phoneNumber").value("79874792176"))
                .andExpect(jsonPath("birthDate").value("1988-05-30"))
                .andExpect(jsonPath("clubCardId").value("1"));
        verify(clientService, times(1)).update(id, updateClientDto);
    }

    @Test
    public void testDeleteClient() throws Exception {
        Long id = 1L;
        doNothing().when(clientService).deleteById(id);
        mockMvc.perform(delete("/api/clients/{id}", id))
                .andExpect(status().isNoContent());
        verify(clientService, times(1)).deleteById(id);
    }
}