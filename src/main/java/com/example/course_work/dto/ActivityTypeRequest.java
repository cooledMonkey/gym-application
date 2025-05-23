package com.example.course_work.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Data
public class ActivityTypeRequest {
    @NotBlank(message = "Название активности не может состоять из одних пробелов")
    private String name;
    private Long trainerId;
}
