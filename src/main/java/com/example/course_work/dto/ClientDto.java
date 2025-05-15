package com.example.course_work.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class ClientDto {
    private String firstName;
    private String lastName;
    private String patronymic;
    private String email;
    private String phoneNumber;
    private Date birthDate;
    private Long clubCardId; // Добавлено!
    // Геттеры и сеттеры...
}