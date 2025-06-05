package com.example.course_work.controller;

import com.example.course_work.dto.ClubCardRequest;
import com.example.course_work.dto.ClubCardResponse;
import com.example.course_work.exception.ClubCardNotFoundException;
import com.example.course_work.exception.GlobalExceptionHandler;
import com.example.course_work.exception.ZeroSessionsLeftException;
import com.example.course_work.service.ClubCardService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@ExtendWith({MockitoExtension.class})
class ClubCardControllerTest {
    private final ObjectMapper objectMapper = new ObjectMapper();
    @InjectMocks
    private ClubCardController clubCardController;

    @Mock
    private ClubCardService clubCardService;

    private MockMvc mockMvc;

    @BeforeEach
    public void setUp() {
        mockMvc = standaloneSetup(clubCardController).setControllerAdvice(new GlobalExceptionHandler()).build();
    }

    @Test
    public void testGetClubCard() throws Exception {
        Long id = 1L;
        when(clubCardService.findById(id)).thenReturn(new ClubCardResponse(id, 1L, 0F, 1));
        mockMvc.perform(get("/api/club-cards/{id}", id)).andExpect(status().isOk()).andExpect(content()
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("id").value(1))
                .andExpect(jsonPath("membershipId").value(1))
                .andExpect(jsonPath("personalDiscount").value(0))
                .andExpect(jsonPath("sessionsLeft").value(1));
        verify(clubCardService, times(1)).findById(id);
    }

    @Test
    public void testThrowGetClubCard() throws Exception {
        Long id = 1L;
        doThrow(new ClubCardNotFoundException(id)).when(clubCardService).findById(any());
        mockMvc.perform(get("/api/club-cards/{id}", id)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
        verify(clubCardService, times(1)).findById(id);
    }

    @Test
    public void testGetAllClubCards() throws Exception {
        when(clubCardService.findAll()).thenReturn(List.of(new ClubCardResponse(1L, 1L, 0F, 1)));
        mockMvc.perform(get("/api/club-cards/"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].membershipId").value(1))
                .andExpect(jsonPath("$[0].personalDiscount").value(0))
                .andExpect(jsonPath("$[0].sessionsLeft").value(1));
        verify(clubCardService, times(1)).findAll();
    }

    @Test
    public void testUpdateClubCard() throws Exception {
        Long id = 1L;
        ClubCardRequest clubCardRequest = new ClubCardRequest(1L, 0F, 1);
        ClubCardResponse clubCardResponse = new ClubCardResponse(id, 1L, 0F, 1);
        when(clubCardService.update(id, clubCardRequest)).thenReturn(clubCardResponse);
        mockMvc.perform(put("/api/club-cards/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(clubCardRequest)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("id").value(1))
                .andExpect(jsonPath("membershipId").value(1))
                .andExpect(jsonPath("personalDiscount").value(0))
                .andExpect(jsonPath("sessionsLeft").value(1));
        verify(clubCardService, times(1)).update(id, clubCardRequest);
    }

    @Test
    public void testCheckIn() throws Exception {
        Long id = 1L;
        ClubCardResponse clubCardResponse = new ClubCardResponse(id, id, 0.2F, 9);
        when(clubCardService.checkIn(id)).thenReturn(clubCardResponse);
        mockMvc.perform(patch("/api/club-cards/{id}/check-in", id)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("id").value(1))
                .andExpect(jsonPath("membershipId").value(1))
                .andExpect(jsonPath("personalDiscount").value(0))
                .andExpect(jsonPath("sessionsLeft").value(9));
        verify(clubCardService, times(1)).checkIn(id);
    }

    @Test
    public void testCheckInIfZero() throws Exception {
        Long id = 1L;
        ClubCardResponse clubCardResponse = new ClubCardResponse(id, id, 0.2F, 0);
        when(clubCardService.checkIn(id)).thenThrow(ZeroSessionsLeftException.class);
        mockMvc.perform(patch("/api/club-cards/{id}/check-in", id)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isConflict());
        verify(clubCardService, times(1)).checkIn(id);
    }

}