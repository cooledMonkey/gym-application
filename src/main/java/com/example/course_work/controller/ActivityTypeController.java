package com.example.course_work.controller;

import com.example.course_work.dto.ActivityTypeRequest;
import com.example.course_work.dto.ActivityTypeResponse;
import com.example.course_work.service.impl.ActivityTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activity-types")
@Tag(name = "Виды активности", description = "Взаимодействие с видами активности")
public class ActivityTypeController {

    private final ActivityTypeService activityTypeService;

    @Autowired
    public ActivityTypeController(ActivityTypeService activityTypeService){
        this.activityTypeService = activityTypeService;
    }

    @Operation(summary = "Получить все виды активности")
    @GetMapping("/")
    public ResponseEntity<List<ActivityTypeResponse>> getActivityType(){
        return ResponseEntity.ok(activityTypeService.findAll());
    }

    @Operation(summary = "Получить вид активности по id")
    @GetMapping("/{id}")
    public ResponseEntity<ActivityTypeResponse> getActivityTypeById(@PathVariable Long id){
        return ResponseEntity.ok(activityTypeService.findById(id));
    }

    @Operation(summary = "Добавить новый вид активности")
    @PostMapping("/")
    public ResponseEntity<ActivityTypeResponse> createActivityType(@Valid @RequestBody ActivityTypeRequest activityTypeRequest){
        return ResponseEntity.ok(activityTypeService.save(activityTypeRequest));}

    @Operation(summary = "Обновить вид активности")
    @PutMapping("/{id}")
    public ResponseEntity<ActivityTypeResponse> updateActivityType(@PathVariable Long id
            , @Valid @RequestBody ActivityTypeRequest activityTypeRequest){
        return ResponseEntity.ok(activityTypeService.update(id, activityTypeRequest));
    }

    @Operation(summary = "Удалить вид активности"
            , description = "Удаляет вид активности если нет абонементов связанных с ней")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteActivityType(@PathVariable Long id){
        activityTypeService.delete(id);
    }

}
