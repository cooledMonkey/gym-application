package com.example.course_work.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class MembershipInfoDto {
    private String name;
    private String lastName;
    private String firstName;
    private String patronymic;
    private Float cost;
    private Integer sessionsNumber;
}
