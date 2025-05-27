package com.example.course_work.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Data
public class MembershipResponse {
    @Schema(example = "1")
    private Long membershipId;
    @Schema(example = "1")
    private Long activityTypeId;
    @Schema(example = "1000")
    private Float cost;
    @Schema(example = "10")
    private Integer sessionsNumber;
}
