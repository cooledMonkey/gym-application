package com.example.course_work.controller;

import com.example.course_work.dto.TrainerRequest;
import com.example.course_work.dto.TrainerResponse;
import com.example.course_work.service.impl.TrainerService;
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
import java.util.TimeZone;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;

@ExtendWith({MockitoExtension.class})
class TrainerControllerTest {
    @InjectMocks
    private TrainerController trainerController;

    @Mock
    private TrainerService trainerService;

    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper().setTimeZone(TimeZone.getDefault());

    @BeforeEach
    public void setUp() {
        mockMvc = standaloneSetup(trainerController).build();
        objectMapper.registerModule(new JavaTimeModule());
    }

    @Test
    public void testGetTrainerById() throws Exception{
        Long trainerId = 1L;
        LocalDate birthDate = LocalDate.of(1988, Month.MAY, 30);
        TrainerResponse trainerResponse = new TrainerResponse("Зина", "Демешкина", "",
                "zinakorzina@.gmail.com", "79874792176", birthDate);
        when(trainerService.findById(trainerId)).thenReturn(trainerResponse);
        mockMvc.perform(get("/api/trainers/{id}", trainerId))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("firstName").value("Зина"))
                .andExpect(jsonPath("lastName").value("Демешкина"))
                .andExpect(jsonPath("patronymic").value(""))
                .andExpect(jsonPath("email").value("zinakorzina@.gmail.com"))
                .andExpect(jsonPath("phoneNumber").value("79874792176"))
                .andExpect(jsonPath("birthDate").value("1988-05-30"));
        verify(trainerService, times(1)).findById(trainerId);
    }

    @Test
    public void testCreateTrainer() throws Exception{
        LocalDate birthDate = LocalDate.of(1988, Month.MAY, 30);
        TrainerRequest trainerRequest = new TrainerRequest("Зина", "Демешкина", "",
                "zinakorzina@.gmail.com", "79874792176", birthDate);
        TrainerResponse trainerResponse = new TrainerResponse("Зина", "Демешкина", "",
                "zinakorzina@.gmail.com", "79874792176", birthDate);
        when(trainerService.save(trainerRequest)).thenReturn(trainerResponse);
        mockMvc.perform(post("/api/trainers/")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(trainerRequest)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("firstName").value("Зина"))
                .andExpect(jsonPath("lastName").value("Демешкина"))
                .andExpect(jsonPath("patronymic").value(""))
                .andExpect(jsonPath("email").value("zinakorzina@.gmail.com"))
                .andExpect(jsonPath("phoneNumber").value("79874792176"))
                .andExpect(jsonPath("birthDate").value("1988-05-30"));
        verify(trainerService, times(1)).save(trainerRequest);
    }

    @Test
    public void testUpdateTrainer() throws Exception{
        Long trainerId = 1L;
        LocalDate birthDate = LocalDate.of(1988, Month.MAY, 30);
        TrainerRequest trainerRequest = new TrainerRequest("Зина", "Демешкина", "",
                "zinakorzina@.gmail.com", "79874792176", birthDate);
        TrainerResponse trainerResponse = new TrainerResponse("Зина", "Демешкина", "",
                "zinakorzina@.gmail.com", "79874792176", birthDate);
        when(trainerService.update(trainerId, trainerRequest)).thenReturn(trainerResponse);
        mockMvc.perform(put("/api/trainers/{id}", trainerId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(trainerRequest)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("firstName").value("Зина"))
                .andExpect(jsonPath("lastName").value("Демешкина"))
                .andExpect(jsonPath("patronymic").value(""))
                .andExpect(jsonPath("email").value("zinakorzina@.gmail.com"))
                .andExpect(jsonPath("phoneNumber").value("79874792176"))
                .andExpect(jsonPath("birthDate").value("1988-05-30"));
        verify(trainerService, times(1)).update(trainerId, trainerRequest);
    }

    @Test
    public void testDeleteTrainer() throws Exception{
        Long trainerId = 1L;
        doNothing().when(trainerService).delete(trainerId);
        mockMvc.perform(delete("/api/trainers/{id}", trainerId))
                .andExpect(status().isNoContent());
        verify(trainerService, times(1)).delete(trainerId);
    }
}