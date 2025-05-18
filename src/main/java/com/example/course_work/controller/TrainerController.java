package com.example.course_work.controller;

import com.example.course_work.dto.TrainerRequest;
import com.example.course_work.dto.TrainerResponse;
import com.example.course_work.service.impl.TrainerService;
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
        return ResponseEntity.ok(trainerService.findAll().stream()
                .map(trainerService::trainerToTrainerResponse).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrainerResponse> getTrainerById(@PathVariable Long id){
        return ResponseEntity.ok(trainerService.trainerToTrainerResponse(trainerService.findById(id)));
    }

    @PostMapping("/")
    public ResponseEntity<TrainerResponse> createTrainer(@RequestBody TrainerRequest trainerRequest){
        return ResponseEntity.ok(trainerService.trainerToTrainerResponse(trainerService
                .save(trainerService.trainerRequestToTrainer(trainerRequest))));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrainerResponse> updateTrainer(@PathVariable Long id, @RequestBody TrainerRequest trainerRequest){
        return ResponseEntity.ok(trainerService.trainerToTrainerResponse(trainerService
                .update(id, trainerService.trainerRequestToTrainer(trainerRequest))));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTrainer(@PathVariable Long id){
        trainerService.delete(id);
    }

}
