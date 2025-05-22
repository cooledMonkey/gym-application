package com.example.course_work.dto;

import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class MembershipRequest {
    private Long activityTypeId;
    @Positive(message = "Цена должна быть больше нуля")
    private Float cost;
    @Positive(message = "Количество занятий должно быть больше нуля")
    private Integer sessionsNumber;
}
