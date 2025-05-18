package com.example.course_work.service.impl;

import com.example.course_work.model.ActivityType;
import com.example.course_work.repository.ActivityTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActivityTypeService {
    private final ActivityTypeRepository activityTypeRepository;

    @Autowired
    public ActivityTypeService(ActivityTypeRepository activityTypeRepository){
        this.activityTypeRepository = activityTypeRepository;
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
}
