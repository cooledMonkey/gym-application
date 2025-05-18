package com.example.course_work.service.impl;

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

}
