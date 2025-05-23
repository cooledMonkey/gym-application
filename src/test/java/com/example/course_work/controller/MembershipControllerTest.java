package com.example.course_work.controller;

import com.example.course_work.dto.MembershipInfoDto;
import com.example.course_work.dto.MembershipRequest;
import com.example.course_work.dto.MembershipResponse;
import com.example.course_work.service.impl.MembershipService;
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

import java.util.List;
import java.util.TimeZone;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@ExtendWith({MockitoExtension.class})
class MembershipControllerTest {
    @InjectMocks
    private MembershipController membershipController;

    @Mock
    private MembershipService membershipService;

    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper().setTimeZone(TimeZone.getDefault());

    @BeforeEach
    public void setUp() {
        mockMvc = standaloneSetup(membershipController).build();
        objectMapper.registerModule(new JavaTimeModule());
    }

    @Test
    public void testGetMemberships() throws Exception {
        when(membershipService.findAll()).thenReturn(
                List.of(new MembershipResponse(1L, 1L, 100F, 100)));
        mockMvc.perform(get("/api/memberships/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].membershipId").value(1))
                .andExpect(jsonPath("$[0].activityTypeId").value(1))
                .andExpect(jsonPath("$[0].cost").value(100))
                .andExpect(jsonPath("$[0].sessionsNumber").value(100));
        verify(membershipService, times(1)).findAll();
    }

    @Test
    public void testGetMembershipById() throws Exception {
        Long id = 1L;
        when(membershipService.findById(id)).thenReturn(
                new MembershipResponse(id, 1L, 100F, 100));
        mockMvc.perform(get("/api/memberships/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("membershipId").value(1))
                .andExpect(jsonPath("activityTypeId").value(1))
                .andExpect(jsonPath("cost").value(100))
                .andExpect(jsonPath("sessionsNumber").value(100));
        verify(membershipService, times(1)).findById(id);
    }

    @Test
    public void testGetMembershipInfo() throws Exception {
        when(membershipService.getMembershipsInfo()).thenReturn(List.of(
                new MembershipInfoDto("Фитнес", "Зина"
                        , "Демешкина", "", 100F, 100)));
        mockMvc.perform(get("/api/memberships/membership-info"))
                .andExpect(jsonPath("$[0]name").value("Фитнес"))
                .andExpect(jsonPath("$[0]lastName").value("Зина"))
                .andExpect(jsonPath("$[0]firstName").value("Демешкина"))
                .andExpect(jsonPath("$[0]patronymic").value(""))
                .andExpect(jsonPath("$[0]cost").value(100))
                .andExpect(jsonPath("$[0]sessionsNumber").value(100));
        verify(membershipService, times(1)).getMembershipsInfo();
    }

    @Test
    public void testCreateMembership() throws Exception {
        Long id = 1L;
        MembershipResponse membershipResponse = new MembershipResponse(id, 1L, 100F, 100);
        MembershipRequest membershipRequest = new MembershipRequest(1L, 100F, 100);
        when(membershipService.save(membershipRequest)).thenReturn(membershipResponse);
        mockMvc.perform(post("/api/memberships/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(membershipResponse)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("membershipId").value(1))
                .andExpect(jsonPath("activityTypeId").value(1))
                .andExpect(jsonPath("cost").value(100))
                .andExpect(jsonPath("sessionsNumber").value(100));
        verify(membershipService, times(1)).save(membershipRequest);
    }

    @Test
    public void testUpdateMembership() throws Exception {
        Long id = 1L;
        MembershipResponse membershipResponse = new MembershipResponse(id, 1L, 100F, 100);
        MembershipRequest membershipRequest = new MembershipRequest(1L, 100F, 100);
        when(membershipService.update(id, membershipRequest)).thenReturn(membershipResponse);
        mockMvc.perform(put("/api/memberships/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(membershipResponse)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("membershipId").value(1))
                .andExpect(jsonPath("activityTypeId").value(1))
                .andExpect(jsonPath("cost").value(100))
                .andExpect(jsonPath("sessionsNumber").value(100));
        verify(membershipService, times(1)).update(id, membershipRequest);
    }

    @Test
    public void testDeleteMembership() throws Exception {
        Long id = 1L;
        doNothing().when(membershipService).delete(id);
        mockMvc.perform(delete("/api/memberships/{id}", id))
                .andExpect(status().isNoContent());
        verify(membershipService, times(1)).delete(id);
    }

}