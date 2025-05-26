package com.example.course_work.service;

import com.example.course_work.dto.ActivityTypeRequest;
import com.example.course_work.dto.ActivityTypeResponse;
import com.example.course_work.model.ActivityType;

import java.util.List;

public interface ActivityTypeService {

    List<ActivityTypeResponse> findAll();

    ActivityTypeResponse findById(Long id);

    ActivityTypeResponse save(ActivityTypeRequest activityTypeRequest);

    ActivityTypeResponse update(Long id, ActivityTypeRequest activityTypeRequest);

    void delete(Long id);

    ActivityTypeResponse activityTypeToActivityTypeResponse(ActivityType activityType);
}
