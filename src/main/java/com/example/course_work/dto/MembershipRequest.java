package com.example.course_work.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@AllArgsConstructor
public class MembershipRequest {
    @Schema(example = "1")
    private Long activityTypeId;
    @Schema(example = "1000")
    @Positive(message = "Цена должна быть больше нуля")
    private Float cost;
    @Schema(example = "10")
    @Positive(message = "Количество занятий должно быть больше нуля")
    private Integer sessionsNumber;
}
