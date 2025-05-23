package com.example.course_work.controller;

import com.example.course_work.dto.ActivityTypeRequest;
import com.example.course_work.dto.ActivityTypeResponse;
import com.example.course_work.service.impl.ActivityTypeService;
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

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith({MockitoExtension.class})
class ActivityTypeControllerTest {
    @InjectMocks
    private ActivityTypeController activityTypeController;

    @Mock
    private ActivityTypeService activityTypeService;

    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper().setTimeZone(TimeZone.getDefault());

    @BeforeEach
    public void setUp() {
        mockMvc = standaloneSetup(activityTypeController).build();
        objectMapper.registerModule(new JavaTimeModule());
    }

    @Test
    public void testGetActivityTypes() throws Exception {
        when(activityTypeService.findAll()).thenReturn(List.of(new ActivityTypeResponse("Зумба", 1L)));
        mockMvc.perform(get("/api/activity-types/"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].name").value("Зумба"))
                .andExpect(jsonPath("$[0].trainerId").value("1"));
        verify(activityTypeService, times(1)).findAll();
    }

    @Test
    public void testGetActivityTypeById() throws Exception {
        Long id = 1L;
        when(activityTypeService.findById(id)).thenReturn(new ActivityTypeResponse("Зумба", 1L));
        mockMvc.perform(get("/api/activity-types/{id}", id))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("name").value("Зумба"))
                .andExpect(jsonPath("trainerId").value("1"));
        verify(activityTypeService, times(1)).findById(id);
    }

    @Test
    public void testCreateActivityType() throws Exception {
        ActivityTypeResponse activityTypeResponse = new ActivityTypeResponse("Зумба", 1L);
        ActivityTypeRequest activityTypeRequest = new ActivityTypeRequest("Зумба", 1L);
        when(activityTypeService.save(activityTypeRequest)).thenReturn(activityTypeResponse);
        mockMvc.perform(post("/api/activity-types/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(activityTypeRequest)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("name").value("Зумба"))
                .andExpect(jsonPath("trainerId").value("1"));
        verify(activityTypeService, times(1)).save(activityTypeRequest);
    }

    @Test
    public void testThrowCreateActivityType() throws Exception {
        Long id = 1L;
        mockMvc.perform(post("/api/activity-types/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "   ",
                                    "trainerId": 1
                                }
                                """))
                .andExpect(status().isBadRequest());
        verify(activityTypeService, times(0)).save(new ActivityTypeRequest("  ", 1L));
    }

    @Test
    public void testUpdateActivityType() throws Exception {
        Long id = 1L;
        ActivityTypeResponse activityTypeResponse = new ActivityTypeResponse("Зумба", 1L);
        ActivityTypeRequest activityTypeRequest = new ActivityTypeRequest("Зумба", 1L);
        when(activityTypeService.update(id, activityTypeRequest)).thenReturn(activityTypeResponse);
        mockMvc.perform(put("/api/activity-types/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(activityTypeRequest)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("name").value("Зумба"))
                .andExpect(jsonPath("trainerId").value("1"));
        verify(activityTypeService, times(1)).update(id, activityTypeRequest);
    }

    @Test
    public void testThrowUpdateActivityType() throws Exception {
        Long id = 1L;
        mockMvc.perform(put("/api/activity-types/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "   ",
                                    "trainerId": 1
                                }
                                """))
                .andExpect(status().isBadRequest());
        verify(activityTypeService, times(0)).update(id, new ActivityTypeRequest("  ", 1L));
    }

    @Test
    public void testDeleteActivityType() throws Exception {
        Long id = 1L;
        doNothing().when(activityTypeService).delete(id);
        mockMvc.perform(delete("/api/activity-types/{id}", id))
                .andExpect(status().isNoContent());
        verify(activityTypeService, times(1)).delete(id);
    }
}