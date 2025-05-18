package com.example.course_work.dto;

import lombok.Data;

@Data
public class MembershipRequest {
    private Long activityTypeId;
    private Float cost;
    private Integer sessionsNumber;
}
