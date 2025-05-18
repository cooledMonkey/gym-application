package com.example.course_work.service.impl;

import com.example.course_work.dto.TrainerRequest;
import com.example.course_work.dto.TrainerResponse;
import com.example.course_work.model.Trainer;
import com.example.course_work.repository.TrainerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainerService {

    private final TrainerRepository trainerRepository;

    @Autowired
    public TrainerService(TrainerRepository trainerRepository){this.trainerRepository = trainerRepository;}

    public List<Trainer> findAll(){return trainerRepository.findAll();}

    public Trainer findById(Long id){return trainerRepository.findById(id).orElse(null);}

    public Trainer save(Trainer trainer){return trainerRepository.save(trainer);}

    public Trainer update(Long id, Trainer trainer){
        if(!trainerRepository.existsById(id)){
            throw new IllegalArgumentException("Trainer not found with id: " + id);
        }
        trainer.setTrainerId(id);
        return trainerRepository.save(trainer);
    }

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
