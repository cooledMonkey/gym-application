package com.example.course_work.dto;

import io.swagger.v3.oas.annotations.media.Schema;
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
    @Schema(example = "1000")
    private Float cost;
    @Schema(example = "10")
    private Integer sessionsNumber;
}
