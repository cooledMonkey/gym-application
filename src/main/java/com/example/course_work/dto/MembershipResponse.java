package com.example.course_work.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class MembershipResponse {
    private Long membershipId;
    private Long activityTypeId;
    private Float cost;
    private Integer sessionsNumber;
}
