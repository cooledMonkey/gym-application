package com.example.course_work.controller;

import com.example.course_work.dto.TrainerRequest;
import com.example.course_work.dto.TrainerResponse;
import com.example.course_work.service.impl.TrainerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/trainers")
public class TrainerController {
    private final TrainerService trainerService;

    @Autowired
    public TrainerController(TrainerService trainerService){
        this.trainerService = trainerService;
    }

    @GetMapping("/")
    public ResponseEntity<List<TrainerResponse>> getTrainers(){
        return ResponseEntity.ok(trainerService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrainerResponse> getTrainerById(@PathVariable Long id){
        return ResponseEntity.ok(trainerService.findById(id));
    }

    @PostMapping("/")
    @ResponseStatus(value = HttpStatus.CREATED)
    public ResponseEntity<TrainerResponse> createTrainer(@Valid  @RequestBody TrainerRequest trainerRequest){
        return ResponseEntity.ok(trainerService.save(trainerRequest));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrainerResponse> updateTrainer(@PathVariable Long id, @Valid @RequestBody TrainerRequest trainerRequest){
        return ResponseEntity.ok(trainerService.update(id, trainerRequest));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public void deleteTrainer(@PathVariable Long id){
        trainerService.delete(id);
    }

}
