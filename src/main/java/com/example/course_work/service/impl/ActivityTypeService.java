package com.example.course_work.service.impl;

import com.example.course_work.dto.ActivityTypeRequest;
import com.example.course_work.dto.ActivityTypeResponse;
import com.example.course_work.exception.TrainerNotFoundException;
import com.example.course_work.model.ActivityType;
import com.example.course_work.model.Trainer;
import com.example.course_work.repository.ActivityTypeRepository;
import com.example.course_work.repository.TrainerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ActivityTypeService {
    private final ActivityTypeRepository activityTypeRepository;
    private final TrainerRepository trainerRepository;

    @Autowired
    public ActivityTypeService(ActivityTypeRepository activityTypeRepository, TrainerRepository trainerRepository){
        this.activityTypeRepository = activityTypeRepository;
        this.trainerRepository = trainerRepository;
    }

    public List<ActivityType> findAll(){return activityTypeRepository.findAll();}

    public ActivityType findById(Long id){return activityTypeRepository.findById(id).orElse(null);}

    public ActivityType save(ActivityType activityType){return activityTypeRepository.save(activityType);}

    public ActivityType update(Long id, ActivityType activityType){
        if(!activityTypeRepository.existsById(id)){
            throw new IllegalArgumentException("Activity type not found with id: " + id);
        }
        activityType.setActivityTypeId(id);
        return activityTypeRepository.save(activityType);
    }

    public void delete(Long id){activityTypeRepository.deleteById(id);}

    public ActivityTypeResponse activityTypeToActivityTypeResponse(ActivityType activityType){
        return new ActivityTypeResponse(activityType.getName(), activityType.getTrainer().getTrainerId());
    }

    public ActivityType activityTypeRequestToActivityType(ActivityTypeRequest activityTypeRequest){
        Optional<Trainer> trainer = trainerRepository.findById(activityTypeRequest.getTrainerId());
        return trainer.map(tr ->{
            var activityType =  new ActivityType();
            activityType.setName(activityTypeRequest.getName());
            activityType.setTrainer(tr);
            return activityType;
        }).orElseThrow(() -> new TrainerNotFoundException(activityTypeRequest.getTrainerId()));
    }
}
