package com.example.course_work.service;

import com.example.course_work.dto.TrainerRequest;
import com.example.course_work.dto.TrainerResponse;

import java.util.List;

public interface TrainerService {

    List<TrainerResponse> findAll();

    TrainerResponse findById(Long id);

    TrainerResponse save(TrainerRequest trainerRequest);

    TrainerResponse update(Long id, TrainerRequest trainerRequest);

    void delete(Long id);
}
