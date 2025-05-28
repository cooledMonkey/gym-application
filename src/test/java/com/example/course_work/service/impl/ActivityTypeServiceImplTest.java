package com.example.course_work.service.impl;

import com.example.course_work.dto.ActivityTypeRequest;
import com.example.course_work.dto.ActivityTypeResponse;
import com.example.course_work.exception.ActivityTypeNotFoundException;
import com.example.course_work.model.ActivityType;
import com.example.course_work.model.Trainer;
import com.example.course_work.repository.ActivityTypeRepository;
import com.example.course_work.repository.TrainerRepository;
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
class ActivityTypeServiceImplTest {
    @InjectMocks
    private ActivityTypeServiceImpl activityTypeService;

    @Mock
    private ActivityTypeRepository activityTypeRepository;

    @Mock
    private TrainerRepository trainerRepository;

    @Test
    void testFindAll() {
        Long id = 1L;
        List<ActivityTypeResponse> activityTypeResponse = List.of(new ActivityTypeResponse("Метание диска", id));
        ActivityType activityType = new ActivityType(id, "Метание диска", new Trainer(id, "Зина",
                "Демешкина", "", "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), List.of()), List.of());
        when(activityTypeRepository.findAll()).thenReturn(List.of(activityType));
        assertEquals(activityTypeResponse, activityTypeService.findAll());
        verify(activityTypeRepository, times(1)).findAll();
    }

    @Test
    void testFindById() {
        Long id = 1L;
        ActivityTypeResponse activityTypeResponse = new ActivityTypeResponse("Метание диска", id);
        ActivityType activityType = new ActivityType(id, "Метание диска", new Trainer(id, "Зина",
                "Демешкина", "", "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), List.of()), List.of());
        when(activityTypeRepository.findById(id)).thenReturn(Optional.of(activityType));
        assertEquals(activityTypeResponse, activityTypeService.findById(id));
        verify(activityTypeRepository, times(1)).findById(id);
    }

    @Test
    void testFindByIdIfNotExist() {
        Long id = 1L;
        when(activityTypeRepository.findById(id)).thenReturn(Optional.empty());
        assertThrows(ActivityTypeNotFoundException.class, () -> activityTypeService.findById(id));
        verify(activityTypeRepository, times(1)).findById(id);
    }

    @Test
    void testSave() {
        Long id = 1L;
        Trainer trainer = new Trainer(id, "Зина",
                "Демешкина", "", "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), List.of());
        ActivityTypeRequest activityTypeRequest = new ActivityTypeRequest("Метание диска", id);
        ActivityTypeResponse activityTypeResponse = new ActivityTypeResponse("Метание диска", id);
        ActivityType activityTypeResult = new ActivityType(id, "Метание диска", trainer, List.of());
        ActivityType activityTypeToSave = new ActivityType("Метание диска", trainer, List.of());
        when(activityTypeRepository.save(activityTypeToSave)).thenReturn(activityTypeResult);
        when(trainerRepository.findById(id)).thenReturn(Optional.of(trainer));
        assertEquals(activityTypeResponse, activityTypeService.save(activityTypeRequest));
        verify(activityTypeRepository, times(1)).save(activityTypeToSave);
    }

    @Test
    void testUpdateIfExist() {
        Long id = 1L;
        Trainer trainer = new Trainer(id, "Зина",
                "Демешкина", "", "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), List.of());
        ActivityTypeRequest activityTypeRequest = new ActivityTypeRequest("Метание диска", id);
        ActivityTypeResponse activityTypeResponse = new ActivityTypeResponse("Метание диска", id);
        ActivityType activityType = new ActivityType(id, "Метание диска", trainer, List.of());
        when(activityTypeRepository.save(activityType)).thenReturn(activityType);
        when(activityTypeRepository.existsById(id)).thenReturn(true);
        when(activityTypeRepository.findById(id)).thenReturn(Optional.of(activityType));
        when(trainerRepository.findById(id)).thenReturn(Optional.of(trainer));
        assertEquals(activityTypeResponse, activityTypeService.update(id, activityTypeRequest));
        verify(activityTypeRepository, times(1)).save(activityType);
    }

    @Test
    void testUpdateIfNotExist() {
        Long id = 1L;
        Trainer trainer = new Trainer(id, "Зина",
                "Демешкина", "", "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), List.of());
        ActivityTypeRequest activityTypeRequest = new ActivityTypeRequest("Метание диска", id);
        ActivityType activityTypeToSave = new ActivityType("Метание диска", trainer, List.of());
        when(activityTypeRepository.existsById(id)).thenReturn(false);
        assertThrows(ActivityTypeNotFoundException.class, () -> activityTypeService.update(id, activityTypeRequest));
        verify(activityTypeRepository, times(0)).save(activityTypeToSave);
    }

    @Test
    void testDelete() {
        Long id = 1L;
        doNothing().when(activityTypeRepository).deleteById(id);
        activityTypeService.delete(id);
        verify(activityTypeRepository, times(1)).deleteById(id);
    }

}