package com.example.course_work.service.impl;

import com.example.course_work.dto.TrainerRequest;
import com.example.course_work.dto.TrainerResponse;
import com.example.course_work.exception.TrainerNotFoundException;
import com.example.course_work.model.Trainer;
import com.example.course_work.repository.TrainerRepository;
import com.example.course_work.service.TrainerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainerServiceImpl implements TrainerService {

    private final TrainerRepository trainerRepository;

    @Autowired
    public TrainerServiceImpl(TrainerRepository trainerRepository){this.trainerRepository = trainerRepository;}

    public List<TrainerResponse> findAll(){
        return trainerRepository.findAll().stream().map(this::trainerToTrainerResponse).toList();
    }

    @Override
    public TrainerResponse findById(Long id){
        return trainerToTrainerResponse(trainerRepository.findById(id).orElseThrow(() ->
                new TrainerNotFoundException(id)));}

    @Override
    public TrainerResponse save(TrainerRequest trainerRequest){
        return trainerToTrainerResponse(trainerRepository.save(trainerRequestToTrainer(trainerRequest)));
    }

    @Override
    public TrainerResponse update(Long id, TrainerRequest trainerRequest){
        if(!trainerRepository.existsById(id)){
            throw new TrainerNotFoundException(id);
        }
        Trainer trainer = trainerRequestToTrainer(trainerRequest);
        trainer.setTrainerId(id);
        trainer.setActivityTypes(trainerRepository.findById(id).get().getActivityTypes());
        return trainerToTrainerResponse(trainerRepository.save(trainer));
    }

    @Override
    public void delete(Long id){trainerRepository.deleteById(id);}

    public TrainerResponse trainerToTrainerResponse(Trainer trainer){
        return new TrainerResponse(trainer.getFirstName()
                , trainer.getLastName(), trainer.getPatronymic(), trainer.getEmail()
                , trainer.getPhoneNumber(), trainer.getBirthDate());
    }

    public Trainer trainerRequestToTrainer(TrainerRequest trainerRequest){
        Trainer trainer = new Trainer();
        trainer.setFirstName(trainerRequest.getFirstName());
        trainer.setLastName(trainerRequest.getLastName());
        trainer.setPatronymic(trainerRequest.getPatronymic());
        trainer.setEmail(trainerRequest.getEmail());
        trainer.setPhoneNumber(trainerRequest.getPhoneNumber());
        trainer.setBirthDate(trainerRequest.getBirthDate());
        return trainer;
    }

}
