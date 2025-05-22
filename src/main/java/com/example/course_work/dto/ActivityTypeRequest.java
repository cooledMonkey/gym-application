package com.example.course_work.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ActivityTypeRequest {
    @NotBlank(message = "Название активности не может состоять из одних пробелов")
    private String name;
    private Long trainerId;
}
