package com.example.course_work.dto;

import lombok.Data;

import java.util.Date;

@Data
public class TrainerRequest {
    private String firstName;
    private String lastName;
    private String patronymic;
    private String email;
    private String phoneNumber;
    private Date birthDate;
}
