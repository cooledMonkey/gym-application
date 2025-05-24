package com.example.course_work.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
public class ClientResponse {
    private String firstName;
    private String lastName;
    private String patronymic;
    @Schema(example = "example@gmail.com")
    private String email;
    @Schema(example = "89876543210")
    private String phoneNumber;
    @Schema(example = "2000-01-01")
    private LocalDate birthDate;
    private Long clubCardId;
}