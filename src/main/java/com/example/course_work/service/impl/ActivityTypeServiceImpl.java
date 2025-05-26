package com.example.course_work.service.impl;

import com.example.course_work.dto.ActivityTypeRequest;
import com.example.course_work.dto.ActivityTypeResponse;
import com.example.course_work.exception.ActivityTypeNotFoundException;
import com.example.course_work.exception.TrainerNotFoundException;
import com.example.course_work.model.ActivityType;
import com.example.course_work.model.Trainer;
import com.example.course_work.repository.ActivityTypeRepository;
import com.example.course_work.repository.TrainerRepository;
import com.example.course_work.service.ActivityTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ActivityTypeServiceImpl implements ActivityTypeService {
    private final ActivityTypeRepository activityTypeRepository;
    private final TrainerRepository trainerRepository;

    @Autowired
    public ActivityTypeServiceImpl(ActivityTypeRepository activityTypeRepository, TrainerRepository trainerRepository){
        this.activityTypeRepository = activityTypeRepository;
        this.trainerRepository = trainerRepository;
    }

    @Override
    public List<ActivityTypeResponse> findAll(){return
            activityTypeRepository.findAll().stream().map(this::activityTypeToActivityTypeResponse).toList();}

    @Override
    public ActivityTypeResponse findById(Long id){
        return activityTypeToActivityTypeResponse(activityTypeRepository.findById(id).orElseThrow(() ->
                new ActivityTypeNotFoundException(id)));
    }

    @Override
    public ActivityTypeResponse save(ActivityTypeRequest activityTypeRequest){
        return activityTypeToActivityTypeResponse(activityTypeRepository.save(
                activityTypeRequestToActivityType(activityTypeRequest)));
    }

    @Override
    public ActivityTypeResponse update(Long id, ActivityTypeRequest activityTypeRequest){
        if(!activityTypeRepository.existsById(id)){
            throw new ActivityTypeNotFoundException(id);
        }
        ActivityType activityType = activityTypeRequestToActivityType(activityTypeRequest);
        activityType.setActivityTypeId(id);
        activityType.setMemberships(activityTypeRepository.findById(id).get().getMemberships());
        return activityTypeToActivityTypeResponse(activityTypeRepository.save(activityType));
    }

    @Override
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
