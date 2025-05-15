package com.example.course_work.dto;

import com.example.course_work.model.ClubCard;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ClientClubCard {
    private Long clientId;

    private String firstName;

    private String lastName;

    private String patronymic;

    private String email;

    private String phoneNumber;

    private Date birthDate;

    private ClubCard clubCard;
}
