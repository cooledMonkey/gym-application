package com.example.course_work.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MembershipActivityTypeTrainerDto {
    private String name;
    private String lastName;
    private String firstName;
    private String patronymic;
    private Float cost;
    private Integer sessionsNumber;
}
