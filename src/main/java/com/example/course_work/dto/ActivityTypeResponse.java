package com.example.course_work.dto;

import com.example.course_work.model.Trainer;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ActivityTypeResponse {
    private String name;
    private Trainer trainerId;
}
