package com.example.course_work.controller;

import com.example.course_work.dto.ActivityTypeRequest;
import com.example.course_work.dto.ActivityTypeResponse;
import com.example.course_work.service.impl.ActivityTypeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activity-types")
public class ActivityTypeController {

    private final ActivityTypeService activityTypeService;

    @Autowired
    public ActivityTypeController(ActivityTypeService activityTypeService){
        this.activityTypeService = activityTypeService;
    }

    @GetMapping("/")
    public ResponseEntity<List<ActivityTypeResponse>> getActivityType(){
        return ResponseEntity.ok(activityTypeService.findAll().stream()
                .map(activityTypeService::activityTypeToActivityTypeResponse).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ActivityTypeResponse> getActivityTypeById(@PathVariable Long id){
        return ResponseEntity.ok(activityTypeService.activityTypeToActivityTypeResponse(activityTypeService
                .findById(id)));
    }

    @PostMapping("/")
    public ResponseEntity<ActivityTypeResponse> createActivityType(@Valid @RequestBody ActivityTypeRequest activityTypeRequest){
        return ResponseEntity.ok(activityTypeService.activityTypeToActivityTypeResponse(activityTypeService
                .save(activityTypeService.activityTypeRequestToActivityType(activityTypeRequest))));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ActivityTypeResponse> updateActivityType(@PathVariable Long id
            , @Valid @RequestBody ActivityTypeRequest activityTypeRequest){
        return ResponseEntity.ok(activityTypeService.activityTypeToActivityTypeResponse(activityTypeService
                .update(id, activityTypeService.activityTypeRequestToActivityType(activityTypeRequest))));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteActivityType(@PathVariable Long id){
        activityTypeService.delete(id);
    }

}
