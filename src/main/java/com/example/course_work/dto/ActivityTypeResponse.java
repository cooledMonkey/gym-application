package com.example.course_work.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@AllArgsConstructor
public class ActivityTypeResponse {
    private String name;
    private Long trainerId;
}
