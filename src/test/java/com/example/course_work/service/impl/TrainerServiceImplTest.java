package com.example.course_work.service.impl;

import com.example.course_work.dto.TrainerRequest;
import com.example.course_work.dto.TrainerResponse;
import com.example.course_work.exception.TrainerNotFoundException;
import com.example.course_work.model.Trainer;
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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith({MockitoExtension.class})
class TrainerServiceImplTest {
    @InjectMocks
    private TrainerServiceImpl trainerService;

    @Mock
    private TrainerRepository repo;

    @Test
    public void testFindAll() {
        Long id = 1L;
        List<TrainerResponse> trainerResponse = List.of(new TrainerResponse("Зина", "Демешкина",
                "", "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30)));
        Trainer trainer = new Trainer(id, "Зина", "Демешкина", "",
                "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), List.of());
        when(repo.findAll()).thenReturn(List.of(trainer));
        List<TrainerResponse> trainerResponseResult = trainerService.findAll();
        assertEquals(trainerResponse, trainerResponseResult);
        verify(repo, times(1)).findAll();
    }

    @Test
    public void testFindById() {
        Long id = 1L;
        TrainerResponse trainerResponse = new TrainerResponse("Зина", "Демешкина", "",
                "zinakorzina@gmail.com", "79874792176", LocalDate.of(1988, Month.MAY, 30));
        Trainer trainer = new Trainer(id, "Зина", "Демешкина", "",
                "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), List.of());
        when(repo.findById(id)).thenReturn(Optional.of(trainer));
        TrainerResponse trainerResponseResult = trainerService.findById(id);
        assertEquals(trainerResponse, trainerResponseResult);
        verify(repo, times(1)).findById(id);
    }

    @Test
    public void testFindByIdIfNotExists() {
        Long id = 1L;
        when(repo.findById(id)).thenReturn(Optional.empty());
        assertThrows(TrainerNotFoundException.class, () -> trainerService.findById(id));
        verify(repo, times(1)).findById(id);
    }

    @Test
    public void testSave() {
        Long id = 1L;
        TrainerResponse trainerResponse = new TrainerResponse("Зина", "Демешкина", "",
                "zinakorzina@gmail.com", "79874792176"
                , LocalDate.of(1988, Month.MAY, 30));
        TrainerRequest trainerRequest = new TrainerRequest("Зина", "Демешкина", "",
                "zinakorzina@gmail.com", "79874792176"
                , LocalDate.of(1988, Month.MAY, 30));
        Trainer trainer = new Trainer(id, "Зина", "Демешкина", "",
                "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), null);
        Trainer saveTrainer = new Trainer(null, "Зина", "Демешкина", "",
                "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), null);
        when(repo.save(saveTrainer)).thenReturn(trainer);
        assertEquals(trainerResponse, trainerService.save(trainerRequest));
        verify(repo, times(1)).save(saveTrainer);
    }

    @Test
    public void testUpdateIfExists() {
        Long id = 1L;
        TrainerResponse trainerResponse = new TrainerResponse("Зина", "Демешкина", "",
                "zinakorzina@gmail.com", "79874792176"
                , LocalDate.of(1988, Month.MAY, 30));
        TrainerRequest trainerRequest = new TrainerRequest("Зина", "Демешкина", "",
                "zinakorzina@gmail.com", "79874792176"
                , LocalDate.of(1988, Month.MAY, 30));
        Trainer trainer = new Trainer(id, "Зина", "Демешкина", "",
                "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), null);
        when(repo.existsById(id)).thenReturn(true);
        when(repo.save(trainer)).thenReturn(trainer);
        when(repo.findById(id)).thenReturn(Optional.of(trainer));
        assertEquals(trainerResponse, trainerService.update(id, trainerRequest));
        verify(repo, times(1)).save(trainer);
    }

    @Test
    public void testUpdateIfNotExists() {
        Long id = 1L;
        TrainerRequest trainerRequest = new TrainerRequest("Зина", "Демешкина", "",
                "zinakorzina@gmail.com", "79874792176"
                , LocalDate.of(1988, Month.MAY, 30));
        Trainer trainer = new Trainer(id, "Зина", "Демешкина", "",
                "zinakorzina@gmail.com", "79874792176",
                LocalDate.of(1988, Month.MAY, 30), null);
        when(repo.existsById(id)).thenReturn(false);
        assertThrows(TrainerNotFoundException.class, () -> trainerService.update(id, trainerRequest));
        verify(repo, times(0)).save(trainer);
    }

    @Test
    public void testDelete() {
        Long id = 1L;
        doNothing().when(repo).deleteById(id);
        trainerService.delete(id);
        verify(repo, times(1)).deleteById(id);
    }
}