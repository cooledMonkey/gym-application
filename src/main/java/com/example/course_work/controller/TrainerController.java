package com.example.course_work.controller;

import com.example.course_work.dto.TrainerRequest;
import com.example.course_work.dto.TrainerResponse;
import com.example.course_work.service.impl.TrainerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trainers")
@Tag(name = "Тренеры", description = "Взаимодействие с тренерами")
public class TrainerController {
    private final TrainerService trainerService;

    @Autowired
    public TrainerController(TrainerService trainerService){
        this.trainerService = trainerService;
    }

    @Operation(summary = "Получить всех тренеров")
    @GetMapping("/")
    public ResponseEntity<List<TrainerResponse>> getTrainers(){
        return ResponseEntity.ok(trainerService.findAll());
    }

    @Operation(summary = "Получить тренера по id")
    @GetMapping("/{id}")
    public ResponseEntity<TrainerResponse> getTrainerById(@PathVariable Long id){
        return ResponseEntity.ok(trainerService.findById(id));
    }

    @Operation(summary = "Добавить нового тренера")
    @PostMapping("/")
    @ResponseStatus(value = HttpStatus.CREATED)
    public ResponseEntity<TrainerResponse> createTrainer(@Valid  @RequestBody TrainerRequest trainerRequest){
        return ResponseEntity.ok(trainerService.save(trainerRequest));
    }

    @Operation(summary = "Обновить инфомацию о тренере")
    @PutMapping("/{id}")
    public ResponseEntity<TrainerResponse> updateTrainer(@PathVariable Long id, @Valid @RequestBody TrainerRequest trainerRequest){
        return ResponseEntity.ok(trainerService.update(id, trainerRequest));
    }

    @Operation(summary = "Удалить информацию о тренере"
            , description = "Удаляет информацию о тренере если нет активностей связанных с ним")
    @DeleteMapping("/{id}")
    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public void deleteTrainer(@PathVariable Long id){
        trainerService.delete(id);
    }

}
